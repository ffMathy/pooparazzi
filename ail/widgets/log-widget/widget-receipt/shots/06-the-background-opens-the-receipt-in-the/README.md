# WidgetReceipt · the background opens the receipt in the app

✅ **Holds.** After one tap on the widget's background, the app opened on Home (Awake, &lt;1m · 9:54 PM) with the receipt sheet "Woke up" / "9:54 PM · Slept 15m" (screen reader window title "Woke up · 9:54 PM"). It has Undo, the nudges −15m, −10m, −5m and +5m (+5m dimmed), Edit and Done. The phone's time is 9:54 PM and the sleep ran from 9:39 PM to 9:54 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the background opens the receipt in the app
Given a sleep just ended with the widget's Woke up, 15 minutes after it started
When the parent taps the widget outside its buttons
Then the app opens on Home with the receipt titled "Woke up ·" the time now, reading "Slept" the sleep's length, with Undo, the nudges, Edit and Done
```

**Test data**

- typed “sleep 15m to now”
- a sleep started 15 minutes ago (9:39 PM), logged with New: US as "sleep 15m to now"
- that sleep ended at 9:54 PM with the 4×2 widget's Woke up

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 15m to now” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 15m to now” at 630,444">

3. after: click at 957,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,453">

4. after: type “sleep 15m to now” at 630,444<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 15m to now” at 630,444">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

6. after: click at 680,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 680,712">

7. after: click at 784,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 784,712">

8. after: click at 252,163<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 252,163">

9. after: click at 784,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 784,712">

**The screen it ended on**, after: click at 784,712

<img src="final.png" width="512" alt="the background opens the receipt in the app: the final screen">
