# WidgetReceipt · the background opens the receipt in the app

✅ **Holds.** Tapping the widget's background opened the app on Home (Awake, &lt;1m · 3:27 AM) with the receipt sheet over it: window title "Woke up · 3:27 AM" (the time now), reading "3:27 AM · Slept 15m", with Undo, the nudges −15m, −10m, −5m and +5m, and Edit and Done.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the background opens the receipt in the app
Given a sleep just ended with the widget's Woke up, 15 minutes after it started
When the parent taps the widget outside its buttons
Then the app opens on Home with the receipt titled "Woke up ·" the time now, reading "Slept" the sleep's length, with Undo, the nudges, Edit and Done
```

**Test data**

- a fresh US install with a sleep started 15 minutes ago (3:12 AM), still running
- that sleep ended at 3:27 AM with Woke up on the 4×2 widget

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,712">

4. after: click at 252,163<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 252,163">

5. 👁 watched, 0.6 s after click at 160,227<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 160,227">

6. 👁 watched, 1.1 s after click at 160,227<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,227">

7. 👁 watched, 1.6 s after click at 160,227<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 160,227">

8. 👁 watched, 2.1 s after click at 160,227<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 160,227">

9. 👁 watched, 2.6 s after click at 160,227<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 160,227">

10. 👁 watched, 3.1 s after click at 160,227<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 160,227">

**The screen it ended on**, after: click at 160,227

<img src="final.png" width="512" alt="the background opens the receipt in the app: the final screen">
