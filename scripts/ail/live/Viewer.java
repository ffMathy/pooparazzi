// The window of the live phone (tools/live/LivePhone.kt), run with `java Viewer.java <live dir> <port>` by
// scripts/ail/run-live.sh: it shows the phone's screen (screen.png in the live dir, rewritten whenever the screen
// changes), scaled to fit, over a bar with Android's Back button, and sends the mouse and the keyboard to the phone as
// a finger and keys: a click or a drag on the screen is a tap or a swipe, the wheel a swipe, Escape is Back. To the
// right of the phone it lists what a screen reader (TalkBack) reads on the screen (spoken.txt in the live dir), and under
// that list a "Fresh install" button starts the app again with no data, as a new install.
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Viewer {
    static final int RESET_WIDTH = 120;
    static final int SCREEN_HEIGHT = 690; // of a 768-pixel display, with the bar under it
    static final int BAR = 44;
    static final int PANEL = 660; // the screen reader's list, to the right of the phone

    public static void main(String[] args) throws Exception {
        File dir = new File(args[0]);
        int port = Integer.parseInt(args[1]);
        File png = new File(dir, "screen.png");
        Socket socket = null;
        for (int i = 0; i < 600 && socket == null; i++) {
            try { socket = new Socket("127.0.0.1", port); } catch (IOException e) { Thread.sleep(500); }
        }
        if (socket == null) throw new IOException("the live phone does not answer on port " + port);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
        while (!png.exists()) Thread.sleep(200);
        Phone phone = new Phone(png, out);
        SwingUtilities.invokeAndWait(() -> {
            JFrame frame = new JFrame("Pooparazzi phone");
            frame.setUndecorated(true);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(phone);
            frame.pack();
            frame.setLocation(0, 0);
            frame.setVisible(true);
            phone.requestFocusInWindow();
        });
        File spoken = new File(dir, "spoken.txt");
        long seen = 0, heard = 0;
        while (true) {
            long modified = png.lastModified();
            if (modified != seen) { seen = modified; phone.load(); }
            long said = spoken.lastModified();
            if (said != heard) { heard = said; phone.hear(spoken); }
            Thread.sleep(50);
        }
    }

    static class Phone extends JComponent {
        final File png;
        final PrintWriter out;
        volatile BufferedImage image;
        volatile java.util.List<String> spoken = java.util.List.of();
        double scale = 1;
        int width = 1, height = 1;

        Phone(File png, PrintWriter out) {
            this.png = png;
            this.out = out;
            load();
            setFocusable(true);
            MouseAdapter mouse = new MouseAdapter() {
                boolean down;
                public void mousePressed(MouseEvent e) {
                    requestFocusInWindow();
                    if (e.getY() < height && e.getX() < width) { down = true; send("down", e); }
                }
                public void mouseDragged(MouseEvent e) { if (down) send("move", e); }
                public void mouseReleased(MouseEvent e) {
                    if (down) { down = false; send("up", e); }
                    else if (e.getY() >= height && e.getX() < width) out.println("back"); // the bar's Back button
                    else if (onFreshInstall(e.getX(), e.getY())) { out.println("reset"); spoken = java.util.List.of("(a fresh install: the app starts again)"); repaint(); }
                }
                public void mouseWheelMoved(MouseWheelEvent e) {
                    if (e.getY() < height && e.getX() < width) out.println("scroll " + px(e.getX()) + " " + px(e.getY()) + " " + e.getWheelRotation());
                }
            };
            addMouseListener(mouse);
            addMouseMotionListener(mouse);
            addMouseWheelListener(mouse);
            addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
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
                    if (c != KeyEvent.CHAR_UNDEFINED && !Character.isISOControl(c)) out.println("text " + c);
                }
            });
        }

        void hear(File file) {
            try { spoken = java.nio.file.Files.readAllLines(file.toPath(), StandardCharsets.UTF_8); repaint(); }
            catch (IOException e) { /* being replaced */ }
        }

        /** The "Fresh install" button, at the foot of the screen reader's list, beside the Back bar. */
        boolean onFreshInstall(int x, int y) { return x >= width + 16 && x <= width + 16 + RESET_WIDTH && y >= height + 6 && y <= height + BAR - 6; }

        int px(int windowCoordinate) { return (int) Math.round(windowCoordinate / scale); }

        void send(String what, MouseEvent e) { out.println(what + " " + px(e.getX()) + " " + px(Math.min(e.getY(), height - 1))); }

        void load() {
            try {
                BufferedImage next = ImageIO.read(png);
                if (next == null) return;
                image = next;
                scale = (double) SCREEN_HEIGHT / next.getHeight();
                width = (int) Math.round(next.getWidth() * scale);
                height = SCREEN_HEIGHT;
                repaint();
            } catch (IOException e) { /* being replaced: the next look reads it */ }
        }

        public Dimension getPreferredSize() { return new Dimension(width + PANEL, height + BAR); }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            BufferedImage shown = image;
            if (shown != null) g2.drawImage(shown, 0, 0, width, height, null);
            // Android's navigation bar: Back.
            g2.setColor(new Color(0x10, 0x10, 0x10));
            g2.fillRect(0, height, width, BAR);
            g2.setColor(new Color(0xE0, 0xE0, 0xE0));
            int cx = width / 2, cy = height + BAR / 2;
            g2.fillPolygon(new int[] {cx - 9, cx + 7, cx + 7}, new int[] {cy, cy - 9, cy + 9}, 3);
            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
            g2.drawString("Back", cx + 14, cy + 4);
            // Beside it, in the panel: a fresh install (the app's data gone, the app started again).
            g2.setColor(new Color(0x1c, 0x1c, 0x1c));
            g2.fillRect(width, height, PANEL, BAR);
            g2.setColor(new Color(0x3a, 0x3a, 0x3a));
            g2.fillRoundRect(width + 16, height + 6, RESET_WIDTH, BAR - 12, 14, 14);
            g2.setColor(new Color(0xe8, 0xe8, 0xe8));
            g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
            g2.drawString("Fresh install", width + 16 + 22, cy + 4);
            g2.setColor(new Color(0xa0, 0xa0, 0xa0));
            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
            g2.drawString("the app as just installed, with no data (takes ~10 s)", width + 16 + RESET_WIDTH + 12, cy + 4);
            // What this phone lacks, so it is not taken for the app's doing.
            int ny = height - 30;
            g2.setColor(new Color(0x2a, 0x2a, 0x2a));
            g2.fillRect(width, ny - 16, PANEL, 46);
            g2.setColor(new Color(0xff, 0xd0, 0x80));
            g2.drawString("Test phone (Robolectric): no Google Play services and no watch app, so the top bar's", width + 16, ny);
            g2.drawString("\"Couldn't save · Tap to retry\" comes from this phone, not the app. No widgets, no notification shade.", width + 16, ny + 16);
            // The screen reader's list.
            int x = width + 16, y = 24, right = width + PANEL - 12;
            g2.setColor(new Color(0x1c, 0x1c, 0x1c));
            g2.fillRect(width, 0, PANEL, height - 46);
            g2.setColor(new Color(0x9a, 0xc8, 0xff));
            g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
            g2.drawString("Screen reader (TalkBack) reads, top to bottom:", x, y);
            g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
            g2.setColor(new Color(0xe8, 0xe8, 0xe8));
            FontMetrics fm = g2.getFontMetrics();
            y += 20;
            for (String line : spoken) {
                String rest = "• " + line;
                while (!rest.isEmpty() && y < height - 50) {
                    int n = rest.length();
                    while (n > 1 && fm.stringWidth(rest.substring(0, n)) > right - x) n--;
                    if (n < rest.length()) { int sp = rest.lastIndexOf(' ', n); if (sp > 2) n = sp; }
                    g2.drawString(rest.substring(0, n), x, y);
                    rest = "   " + rest.substring(n).trim();
                    if (rest.isBlank()) rest = "";
                    y += 16;
                }
            }
        }
    }
}
