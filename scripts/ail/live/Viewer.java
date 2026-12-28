// The window of the live phone (tools/live/phone/LivePhone.kt) and the watch joined to it (tools/live/watch/LiveWatch.kt),
// run with `java Viewer.java <live dir> <port> [<watch dir> <watch port>]` by
// scripts/ail/run-live.sh: it shows the phone's screen (screen.png in the live dir, rewritten whenever the screen
// changes), scaled to fit, over Android's navigation bar (Back, Home, and the notification shade), and sends the mouse and the keyboard to the phone as
// a finger and keys: a click or a drag on the screen is a tap or a swipe, the wheel a swipe, Escape is Back. To the
// right of the phone it lists what a screen reader (TalkBack) reads on the screen (spoken.txt in the live dir), and under
// that list its buttons start the app again with no data, as a new install on a phone in the US, the UK or Denmark,
// (with the last week of a sample baby logged, and on the build with a backup, on the Firebase emulators, as toggled), and
// switch the phone's clock between real time, 0.85 s per action and 0.3 s per action.
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Viewer {
    // The buttons under the screen reader's list: a fresh install in each region, the phone's clock, and a step of
    // it with nothing touched.
    static final String[][] PHONE_BUTTONS = {
        {"reset en-US", "New: US"}, {"reset en-GB", "UK"}, {"reset da-DK", "Denmark"},
        {"week", "+ a week"}, {"backup", "+ backup"}, {"clock", ""}, {"wait", "Wait a step"}, {"pass 5m", "+5 min"},
        {"pass 1h", "+1 h"}, {"switch", "Watch"},
    };
    static final int[] PHONE_WIDTHS = {56, 30, 56, 58, 62, 118, 80, 48, 36, 50};
    // The watch's: back to the phone, a new install of the watch alone, and its clock.
    static final String[][] WATCH_BUTTONS = {{"switch", "Phone"}, {"reset", "New watch"}, {"apart", ""}, {"clock", ""}, {"wait", "Wait a step"}};
    static final int[] WATCH_WIDTHS = {60, 84, 140, 150, 100};
    static final int WATCH_SIZE = 454; // the watch at its own pixels (227 dp at xhdpi)
    static final int SCREEN_HEIGHT = 690; // of a 768-pixel display, with the bar under it
    static final int BAR = 44;
    static final int WINDOW_WIDTH = 979; // the window: the phone (about 319 wide) and the panel
    // The phone's panel, top to bottom: the screen reader's list, the close-up of the phone at its own pixels (ZOOM),
    // the Logs box and what the phone made of it (LOGS), the notes (NOTES), the buttons. The watch's has no close-up
    // (the watch shows at its own pixels) and no Logs box.
    static final int NOTES = 187, LOGS = 74, ZOOM = 236;

    public static void main(String[] args) throws Exception {
        Phone phone = connect(new File(args[0]), Integer.parseInt(args[1]), false);
        // The watch joined to the phone, when run-live.sh started one: the window's Watch button shows it instead.
        Phone watch = args.length >= 4 ? connect(new File(args[2]), Integer.parseInt(args[3]), true) : null;
        if (watch == null) { phone.buttons = java.util.Arrays.copyOf(PHONE_BUTTONS, PHONE_BUTTONS.length - 1); }
        SwingUtilities.invokeAndWait(() -> {
            JFrame frame = new JFrame("Pooparazzi phone");
            frame.setUndecorated(true);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            CardLayout cards = new CardLayout();
            JPanel both = new JPanel(cards);
            both.add(phone, "phone");
            if (watch != null) both.add(watch, "watch");
            Runnable toWatch = () -> { cards.show(both, "watch"); watch.requestFocusInWindow(); };
            Runnable toPhone = () -> { cards.show(both, "phone"); phone.requestFocusInWindow(); };
            phone.toOther = toWatch;
            if (watch != null) watch.toOther = toPhone;
            frame.add(both);
            frame.pack();
            frame.setLocation(0, 0);
            frame.setVisible(true);
            phone.requestFocusInWindow();
        });
        while (true) {
            phone.poll();
            if (watch != null) watch.poll();
            Thread.sleep(50);
        }
    }

    /** The window's side of one device: its socket, and the files it writes in its live dir. */
    static Phone connect(File dir, int port, boolean watch) throws Exception {
        File png = new File(dir, "screen.png");
        Socket socket = null;
        for (int i = 0; i < 600 && socket == null; i++) {
            try { socket = new Socket("127.0.0.1", port); } catch (IOException e) { Thread.sleep(500); }
        }
        if (socket == null) throw new IOException("the live " + (watch ? "watch" : "phone") + " does not answer on port " + port);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
        while (!png.exists()) Thread.sleep(200);
        return new Phone(png, out, watch);
    }

    /** A device on the window: the phone, or the watch (round, at its own pixels, with its crown on the wheel). */
    static class Phone extends JComponent {
        final File png;
        final PrintWriter out;
        final boolean watch;
        String[][] buttons;
        int[] widths;
        final int panel, zoom, logsH, notesH;
        final int clockAt, waitAt, weekAt, backupAt, switchAt, apartAt;
        int top; // where the device's screen starts (the watch's sits in the middle of the column)
        Runnable toOther = () -> { };
        long seen, heard, told, read = -1;

        /** Reads what the device wrote since the last look. */
        void poll() {
            File dir = png.getParentFile();
            File logged = new File(dir, "logs.txt"), status = new File(dir, "status.txt"), spoken = new File(dir, "spoken.txt");
            long given = logged.exists() ? logged.lastModified() : 0;
            if (given != read) { read = given; logged(logged); }
            long now = status.lastModified();
            if (now != told) { told = now; status(status); }
            long modified = png.lastModified();
            if (modified != seen) { seen = modified; load(); }
            long said = spoken.lastModified();
            if (said != heard) { heard = said; hear(spoken); }
        }
        volatile BufferedImage image;
        volatile java.util.List<String> spoken = java.util.List.of();
        double scale = 1;
        int width = 1, height = 1;
        boolean painted; // the phone has been drawn on the window once

        Phone(File png, PrintWriter out, boolean watch) {
            this.png = png;
            this.out = out;
            this.watch = watch;
            buttons = watch ? WATCH_BUTTONS : PHONE_BUTTONS;
            widths = watch ? WATCH_WIDTHS : PHONE_WIDTHS;
            zoom = watch ? 0 : ZOOM;
            logsH = watch ? 0 : LOGS;
            notesH = watch ? 127 : NOTES;
            panel = WINDOW_WIDTH - (watch ? WATCH_SIZE : 319);
            clockAt = index("clock"); waitAt = index("wait"); weekAt = index("week"); backupAt = index("backup"); switchAt = index("switch"); apartAt = index("apart");
            load();
            setFocusable(true);
            MouseAdapter mouse = new MouseAdapter() {
                boolean down;
                public void mousePressed(MouseEvent e) {
                    requestFocusInWindow();
                    // The Logs box takes the keys while it is clicked; a click anywhere else gives them back to the phone.
                    boolean box = logsH > 0 && e.getX() >= width + 10 && e.getY() >= logsTop() + 4 && e.getY() <= logsTop() + 40;
                    if (box && e.getX() >= width + panel - 34) { logs.setLength(0); typing = true; repaint(); return; }
                    if (box != typing) { typing = box; repaint(); }
                    // A right-click: a long press where it points (a held finger), for what a click can't hold.
                    if (SwingUtilities.isRightMouseButton(e)) {
                        if (onScreen(e.getX(), e.getY())) send("hold", e);
                        else if (inZoom(e.getX(), e.getY())) sendZoomed("hold", e);
                        return;
                    }
                    if (onScreen(e.getX(), e.getY())) { down = true; send("down", e); }
                    else if (inZoom(e.getX(), e.getY())) { down = true; sendZoomed("down", e); }
                }
                public void mouseDragged(MouseEvent e) { if (down) { if (zoomed) sendZoomed("move", e); else send("move", e); } }
                public void mouseReleased(MouseEvent e) {
                    if (SwingUtilities.isRightMouseButton(e)) return;
                    if (down) { down = false; if (zoomed) sendZoomed("up", e); else send("up", e); zoomed = false; }
                    // The navigation bar: Back, Home, and the notification shade, each a third of it (the watch's: Back,
                    // its face, its tile).
                    else if (e.getY() >= height && e.getX() < width) out.println(nav()[Math.min(2, e.getX() * 3 / width)]);
                    else {
                        int b = buttonAt(e.getX(), e.getY());
                        if (b >= 0 && b == switchAt) { toOther.run(); return; }
                        if (b >= 0 && b == weekAt) { weekNext = !weekNext; repaint(); return; }
                        if (b >= 0 && b == backupAt) { backupNext = !backupNext; repaint(); return; }
                        // Real time, then 0.85 s per action, then 0.3 s, then real time again.
                        if (b >= 0 && b == apartAt) { out.println(apart ? "apart off" : "apart on"); return; }
                        if (b >= 0 && b == clockAt) out.println(step == 0 ? "clock 850" : step == 850 ? "clock 300" : "clock real");
                        else if (b >= 0 && b == waitAt) { if (step > 0) out.println("wait"); }
                        // +5 min, +1 h: that much of the phone's time goes by at once (the watch's with it).
                        else if (b >= 0 && buttons[b][0].startsWith("pass ")) out.println(buttons[b][0]);
                        else if (b >= 0 && watch) { out.println("reset"); spoken = java.util.List.of("(a fresh install of the watch: the app starts again)"); repaint(); }
                        else if (b >= 0) { out.println(buttons[b][0] + (weekNext ? " week" : "") + (backupNext ? " backup" : "") + (logs.toString().isBlank() ? "" : " logs " + logs.toString().replace('\n', ' '))); spoken = java.util.List.of("(a fresh install: the app starts again)"); touchedY = -1; repaint(); }
                    }
                }
                public void mouseWheelMoved(MouseWheelEvent e) {
                    // On the watch the wheel is its crown, wherever the pointer is on the watch.
                    if (watch && e.getX() < width && e.getY() < height) out.println("rotary " + e.getWheelRotation());
                    else if (onScreen(e.getX(), e.getY())) out.println("scroll " + px(e.getX()) + " " + px(e.getY() - top) + " " + e.getWheelRotation());
                    // Over the screen reader's list: scrolls the list.
                    else if (e.getX() >= width) { readFrom = Math.max(0, readFrom + 3 * e.getWheelRotation()); repaint(); }
                }
            };
            addMouseListener(mouse);
            addMouseMotionListener(mouse);
            addMouseWheelListener(mouse);
            addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    if (typing) {
                        switch (e.getKeyCode()) {
                            case KeyEvent.VK_BACK_SPACE -> { if (logs.length() > 0) logs.setLength(logs.length() - 1); }
                            case KeyEvent.VK_ENTER, KeyEvent.VK_ESCAPE, KeyEvent.VK_TAB -> typing = false;
                            default -> { }
                        }
                        repaint();
                        return;
                    }
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_ESCAPE -> out.println("back");
                        case KeyEvent.VK_ENTER -> out.println("key ENTER");
                        case KeyEvent.VK_BACK_SPACE -> out.println("key DEL");
                        case KeyEvent.VK_DELETE -> out.println("key FORWARD_DEL");
                        case KeyEvent.VK_TAB -> out.println("key TAB");
                        case KeyEvent.VK_UP -> out.println("key DPAD_UP");
                        case KeyEvent.VK_DOWN -> out.println("key DPAD_DOWN");
                        case KeyEvent.VK_LEFT -> out.println("key DPAD_LEFT");
                        case KeyEvent.VK_RIGHT -> out.println("key DPAD_RIGHT");
                        default -> { }
                    }
                }
                public void keyTyped(KeyEvent e) {
                    char c = e.getKeyChar();
                    if (c == KeyEvent.CHAR_UNDEFINED || Character.isISOControl(c)) return;
                    if (typing) { logs.append(c); repaint(); } else out.println("text " + c);
                }
            });
        }

        void hear(File file) {
            try {
                java.util.List<String> said = java.nio.file.Files.readAllLines(file.toPath(), StandardCharsets.UTF_8);
                if (!said.equals(spoken)) { spoken = said; readFrom = 0; repaint(); }
            }
            catch (IOException e) { /* being replaced */ }
        }

        final StringBuilder logs = new StringBuilder(); // the Logs box: what each New logs before the app starts
        volatile boolean typing; // whether keys go to the Logs box, not the phone
        volatile String logsSaid = ""; // what the phone logged from it at the last New (logs.txt)

        int logsTop() { return height - notesH - logsH; }

        void logged(File file) {
            try { logsSaid = file.exists() ? java.nio.file.Files.readString(file.toPath(), StandardCharsets.UTF_8).trim() : ""; repaint(); }
            catch (IOException e) { /* being replaced */ }
        }

        volatile int readFrom; // the first line of the screen reader's list shown, as scrolled
        volatile String region = "en-US";
        volatile boolean week, backup;
        volatile boolean weekNext, backupNext; // what the next New brings, as toggled
        volatile boolean apart; // the watch's phone out of reach
        volatile int step; // ms per action of the step clock, 0 for real time

        void status(File file) {
            try {
                String[] words = java.nio.file.Files.readString(file.toPath(), StandardCharsets.UTF_8).trim().split(" ");
                region = words[0];
                java.util.List<String> rest = java.util.Arrays.asList(words).subList(Math.min(2, words.length), words.length);
                week = rest.contains("week");
                backup = rest.contains("backup");
                apart = rest.contains("apart");
                step = words.length > 1 && words[1].matches("\\d+") ? Integer.parseInt(words[1]) : 0;
                repaint();
            } catch (IOException e) { /* being replaced */ }
        }

        int buttonLeft(int i) { int x = width + 10; for (int j = 0; j < i; j++) x += widths[j] + 6; return x; }

        int buttonWidth(int i) { return widths[i]; }

        String[] nav() { return watch ? new String[] {"back", "face", "tile"} : new String[] {"back", "home", "shade"}; }

        /** Which of [BUTTONS], at the foot of the screen reader's list beside the Back bar, is at x, y; -1 for none. */
        int buttonAt(int x, int y) {
            if (y < height + 6 || y > height + BAR - 6) return -1;
            for (int i = 0; i < buttons.length; i++) if (x >= buttonLeft(i) && x <= buttonLeft(i) + buttonWidth(i)) return i;
            return -1;
        }

        int px(int windowCoordinate) { return (int) Math.round(windowCoordinate / scale); }

        int index(String command) { for (int i = 0; i < buttons.length; i++) if (buttons[i][0].equals(command)) return i; return -1; }

        /** Whether x, y is on the device's screen. */
        boolean onScreen(int x, int y) { return x < width && y >= top && y < top + imageHeight; }

        int imageHeight = 1;

        void send(String what, MouseEvent e) {
            int y = px(Math.max(0, Math.min(e.getY() - top, imageHeight - 1)));
            if (what.equals("down")) touchedY = y;
            out.println(what + " " + px(e.getX()) + " " + y);
        }

        // The close-up: a band of the phone at its own pixels (about twice the size of the phone beside it), around the
        // last touch, so that small text (a chart's readout) can be read. A touch on it is a touch on the phone there.
        volatile int touchedY = -1; // the phone's y of the last touch; -1 before any
        int bandTop; // the phone's y at the close-up's top, as last drawn
        boolean zoomed; // the touch going on began on the close-up

        int zoomTop() { return logsTop() - zoom; }

        int zoomLeft() { return width + 10; }

        boolean inZoom(int x, int y) {
            BufferedImage shown = image;
            return shown != null && x >= zoomLeft() && x < zoomLeft() + shown.getWidth() && y >= zoomTop() + 22 && y < logsTop() - 4;
        }

        void sendZoomed(String what, MouseEvent e) {
            BufferedImage shown = image;
            if (shown == null) return;
            if (what.equals("down")) zoomed = true;
            int x = Math.max(0, Math.min(shown.getWidth() - 1, e.getX() - zoomLeft()));
            int y = Math.max(0, Math.min(shown.getHeight() - 1, bandTop + e.getY() - (zoomTop() + 22)));
            // The band stays where it is while this touch goes on (touchedY moves it at the next one).
            out.println(what + " " + x + " " + y);
            if (what.equals("up")) touchedY = y;
        }

        void load() {
            try {
                BufferedImage next = ImageIO.read(png);
                if (next == null) return;
                image = next;
                scale = watch ? 1 : (double) SCREEN_HEIGHT / next.getHeight();
                width = watch ? WATCH_SIZE : (int) Math.round(next.getWidth() * scale);
                imageHeight = (int) Math.round(next.getHeight() * scale);
                height = SCREEN_HEIGHT;
                top = watch ? (SCREEN_HEIGHT - imageHeight) / 2 : 0;
                repaint();
            } catch (IOException e) { /* being replaced: the next look reads it */ }
        }

        public Dimension getPreferredSize() { return new Dimension(WINDOW_WIDTH, SCREEN_HEIGHT + BAR); }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            BufferedImage shown = image;
            if (watch) { g2.setColor(new Color(0x0c, 0x0c, 0x0c)); g2.fillRect(0, 0, width, height); }
            if (shown != null) {
                // The watch round, as its screen is: what Robolectric draws past the circle is not on a watch.
                if (watch) g2.setClip(new java.awt.geom.Ellipse2D.Float(0, top, width, imageHeight));
                g2.drawImage(shown, 0, top, width, imageHeight, null);
                g2.setClip(null);
                // The phone is on the window: run-live.sh says ready only now (a cold JVM can map it black for seconds).
                if (!painted) {
                    painted = true;
                    try { new File(png.getParentFile(), "painted").createNewFile(); } catch (IOException e) { /* run-live.sh waits on */ }
                }
            }
            // Android's navigation bar: Back, Home, and (for Recents) the notification shade.
            g2.setColor(new Color(0x10, 0x10, 0x10));
            g2.fillRect(0, height, width, BAR);
            g2.setColor(new Color(0xE0, 0xE0, 0xE0));
            int cy = height + BAR / 2;
            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
            int bx = width / 6 - 14;
            g2.fillPolygon(new int[] {bx - 9, bx + 7, bx + 7}, new int[] {cy, cy - 9, cy + 9}, 3);
            g2.drawString("Back", bx + 12, cy + 4);
            int hx = width / 2 - 16;
            g2.fillOval(hx - 8, cy - 8, 16, 16);
            g2.drawString(watch ? "Face" : "Home", hx + 12, cy + 4);
            int sx = width * 5 / 6 - 26;
            g2.drawLine(sx - 8, cy - 4, sx, cy + 4);
            g2.drawLine(sx, cy + 4, sx + 8, cy - 4);
            g2.drawString(watch ? "Tile" : "Shade", sx + 12, cy + 4);
            // Beside it, in the panel: a fresh install (the app's data gone, the app started again).
            g2.setColor(new Color(0x1c, 0x1c, 0x1c));
            g2.fillRect(width, height, panel, BAR);
            g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
            for (int i = 0; i < buttons.length; i++) {
                String label = i == apartAt ? (apart ? "Phone: out of reach" : "Phone: in reach") : i == clockAt ? (step > 0 ? "Clock: " + (step / 1000.0) + " s/step" : "Clock: real time") : buttons[i][1];
                boolean on = i == apartAt ? apart : i == clockAt ? step > 0 : i == weekAt ? weekNext : i == backupAt ? backupNext : !watch && buttons[i][0].equals("reset " + region);
                g2.setColor(on ? new Color(0x2f, 0x4f, 0x7a) : new Color(0x3a, 0x3a, 0x3a));
                g2.fillRoundRect(buttonLeft(i), height + 6, buttonWidth(i), BAR - 12, 14, 14);
                // Waiting a step only means something on the stepped clock.
                g2.setColor(i == waitAt && step == 0 ? new Color(0x80, 0x80, 0x80) : new Color(0xe8, 0xe8, 0xe8));
                g2.drawString(label, buttonLeft(i) + (buttonWidth(i) - g2.getFontMetrics().stringWidth(label)) / 2, cy + 4);
            }
            // What the buttons do, and what this phone lacks, so it is not taken for the app's doing.
            int ny = height - notesH + 16;
            g2.setColor(new Color(0x2a, 0x2a, 0x2a));
            g2.fillRect(width, height - notesH - logsH, panel, notesH + logsH);
            g2.setColor(new Color(0xff, 0xd0, 0x80));
            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
            String[] notes = watch ? new String[] {
                "The watch joined to the phone: what either logs reaches the other, as through",
                "Play services. The wheel turns its crown. Face: the watch face, with the app's",
                "complications and its Ongoing Activity; Tile: the app's tile. Tap either, or",
                "the face's Pooparazzi, for the app. New watch: the watch alone as just installed",
                "(the phone's New starts both again). Back: a swipe right; on the tile, the face.",
                "Phone: back to the phone. Phone: in reach / out of reach puts the phone away from the",
                "watch and back: logs wait on each device until they meet again.",
            } : new String[] {
                "New: the app as just installed (~10 s), on a phone in that region. Toggled on, for each New after: + a week: a",
                "sample baby's last 9 days logged; + backup: the build with a backup, on the Firebase emulators (emptied at New).",
                "Home: the home screen, its widgets and Mail. Right-click: a long press (on a widget: its sizes). Shade, or a drag",
                "down from the top edge: the notifications. Logs: what New logs first, for a Given (click the box, type, then New;",
                "it stays for the next New; × clears). Split by ; each is food, breast, bottle, feed (just the time), pee, poop,",
                "pee+poop or sleep, then when: 4d 08:00 (4 days ago at 8:00; 0d: today), 2h58m or 15m (that long ago), or now.",
                "Sleeps: sleep 1d 13:00 to 1d 14:00, sleep 20m to now (running). at 02:46 (or at sun 02:46, at 2026-12-24 02:46): New",
                "starts the phone's clock then, and the logs count back from it. Clock (real time, 0.85 s, 0.3 s a step): stepped, the",
                "phone's time stands still between actions; back on real time it catches up. +5 min, +1 h: that much of the phone's",
                "time (and the watch's) goes by at once; what comes due in it fires.",
                "No Play services or watch: \"Couldn't save\" is the phone's.",
            };
            for (int i = 0; i < notes.length; i++) g2.drawString(notes[i], width + 16, ny + 15 * i);
            if (logsH > 0) {
            // The Logs box, and what the phone made of it at the last New.
            int ly = logsTop();
            g2.setColor(typing ? new Color(0x14, 0x14, 0x14) : new Color(0x22, 0x22, 0x22));
            g2.fillRoundRect(width + 10, ly + 4, panel - 20, 36, 8, 8);
            g2.setColor(typing ? new Color(0x9a, 0xc8, 0xff) : new Color(0x55, 0x55, 0x55));
            g2.drawRoundRect(width + 10, ly + 4, panel - 20, 36, 8, 8);
            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
            FontMetrics lm = g2.getFontMetrics();
            int boxText = panel - 64;
            String typed = logs.toString();
            java.util.List<String> logRows = new java.util.ArrayList<>();
            for (String rest = typed; !rest.isEmpty(); ) {
                int n = rest.length();
                while (n > 1 && lm.stringWidth(rest.substring(0, n)) > boxText) n--;
                logRows.add(rest.substring(0, n));
                rest = rest.substring(n);
            }
            if (logRows.isEmpty()) {
                g2.setColor(new Color(0x88, 0x88, 0x88));
                logRows.add(typing ? "" : "Logs for New: click here and type, e.g. food 1d 08:00; sleep 20m to now");
            } else g2.setColor(new Color(0xe8, 0xe8, 0xe8));
            java.util.List<String> showLogs = logRows.subList(Math.max(0, logRows.size() - 2), logRows.size());
            for (int i = 0; i < showLogs.size(); i++) {
                String row = showLogs.get(i) + (typing && i == showLogs.size() - 1 ? "▏" : "");
                g2.drawString(row, width + 18, ly + 19 + 15 * i);
            }
            g2.setColor(new Color(0xb0, 0xb0, 0xb0));
            g2.drawString("×", width + panel - 26, ly + 27);
            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
            String said = logsSaid.replace('\n', ' ');
            g2.setColor(!said.startsWith("Logged") ? new Color(0xff, 0x90, 0x80) : new Color(0xa8, 0xd8, 0xa0));
            FontMetrics sm = g2.getFontMetrics();
            for (int i = 0; i < 2 && !said.isEmpty(); i++) {
                int n = said.length();
                while (n > 1 && sm.stringWidth(said.substring(0, n)) > panel - 32) n--;
                if (i == 1 && n < said.length()) { while (n > 1 && sm.stringWidth(said.substring(0, n) + "…") > panel - 32) n--; g2.drawString(said.substring(0, n) + "…", width + 16, ly + 55 + 13 * i); break; }
                g2.drawString(said.substring(0, n), width + 16, ly + 55 + 13 * i);
                said = said.substring(n);
            }
            }
            if (zoom > 0) {
            // The close-up.
            g2.setColor(new Color(0x16, 0x16, 0x16));
            g2.fillRect(width, zoomTop(), panel, zoom);
            g2.setColor(new Color(0x9a, 0xc8, 0xff));
            g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
            g2.drawString(touchedY < 0 ? "Close-up, at the phone's own pixels (the top of the screen until something is touched):"
                : "Close-up, at the phone's own pixels, around the last touch (touch it here too):", width + 16, zoomTop() + 15);
            if (shown != null) {
                int band = zoom - 26;
                // A third of it above the touch and the rest under it: what a touch shows (a readout, a legend) mostly comes
                // under the finger.
                bandTop = Math.max(0, Math.min(shown.getHeight() - band, touchedY < 0 ? 0 : touchedY - band / 3));
                int zx = zoomLeft(), zy = zoomTop() + 22, zw = Math.min(shown.getWidth(), panel - 20);
                g2.drawImage(shown, zx, zy, zx + zw, zy + band, 0, bandTop, zw, bandTop + band, null);
                g2.setColor(new Color(0x55, 0x55, 0x55));
                g2.drawRect(zx - 1, zy - 1, zw + 1, band + 1);
            }
            }
            // The screen reader's list.
            int x = width + 16, y = 24, right = width + panel - 12;
            g2.setColor(new Color(0x1c, 0x1c, 0x1c));
            g2.fillRect(width, 0, panel, zoomTop());
            g2.setColor(new Color(0x9a, 0xc8, 0xff));
            g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
            g2.drawString("Screen reader (TalkBack) reads, top to bottom:", x, y);
            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
            g2.setColor(new Color(0xe8, 0xe8, 0xe8));
            FontMetrics fm = g2.getFontMetrics();
            y += 20;
            // Wrapped to the panel's width, then shown from where the list is scrolled to.
            java.util.List<String> rows = new java.util.ArrayList<>();
            for (String line : spoken) {
                String rest = "• " + line;
                while (!rest.isEmpty()) {
                    int n = rest.length();
                    while (n > 1 && fm.stringWidth(rest.substring(0, n)) > right - x) n--;
                    if (n < rest.length()) { int sp = rest.lastIndexOf(' ', n); if (sp > 2) n = sp; }
                    rows.add(rest.substring(0, n));
                    rest = "   " + rest.substring(n).trim();
                    if (rest.isBlank()) rest = "";
                }
            }
            int fit = (zoomTop() - 4 - y) / 16;
            if (rows.size() > fit) fit -= 2; // room for the hints above and below
            int from = Math.min(readFrom, Math.max(0, rows.size() - fit));
            readFrom = from;
            if (from > 0) {
                g2.setColor(new Color(0xff, 0xd0, 0x80));
                g2.drawString("▲ " + lines(from) + " above: turn the wheel up over this list", x, y);
                g2.setColor(new Color(0xe8, 0xe8, 0xe8));
                y += 16;
            }
            for (int i = from; i < rows.size() && i < from + fit; i++, y += 16) g2.drawString(rows.get(i), x, y);
            int below = rows.size() - from - fit;
            if (below > 0) {
                g2.setColor(new Color(0xff, 0xd0, 0x80));
                g2.drawString("▼ " + lines(below) + " more: turn the wheel down over this list", x, y);
            }
        }
    }

    static String lines(int n) { return n == 1 ? "1 line" : n + " lines"; }
}
