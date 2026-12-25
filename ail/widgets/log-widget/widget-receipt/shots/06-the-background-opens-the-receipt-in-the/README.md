# WidgetReceipt · the background opens the receipt in the app

✅ **Holds.** Tapping the widget's background opened the app on Home ("Awake", 6:37 AM behind the sheet) with the receipt. Its window title is read as "Woke up · 6:37 AM", the time now; on screen this is the heading "Woke up" with "6:37 AM · Slept 15m" on the line below. 15m is the sleep's length (6:22 to 6:37 AM). Undo, the nudges −15m, −10m, −5m and +5m (+5m dimmed), Edit and Done are all shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the background opens the receipt in the app
Given a sleep just ended with the widget's Woke up, 15 minutes after it started
When the parent taps the widget outside its buttons
Then the app opens on Home with the receipt titled "Woke up ·" the time now, reading "Slept" the sleep's length, with Undo, the nudges, Edit and Done
```

**Test data**

- a sleep started 15 minutes ago (6:22 AM), logged at a new US install
- that sleep ended at 6:37 AM with Woke up on the 4×2 widget

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.2 s after click at 359,712">

3. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.2 s after click at 359,712">

4. 👁 watched, click at 161,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 161,712">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 252,163<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 252,163">

7. 👁 watched, 1.1 s after click at 160,227<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 160,227">

8. 👁 watched, 2.1 s after click at 160,227<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 160,227">

9. 👁 watched, 3.1 s after click at 160,227<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 160,227">

**The screen it ended on**, after: click at 160,227

<img src="final.png" width="512" alt="the background opens the receipt in the app: the final screen">
