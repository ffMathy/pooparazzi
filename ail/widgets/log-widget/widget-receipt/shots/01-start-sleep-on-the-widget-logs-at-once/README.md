# WidgetReceipt · Start sleep on the widget logs at once

✅ **Holds.** After one tap on Start sleep on the 4×2 widget, its status row read "Sleep started at 3:19 AM" (the time then) with Undo, spoken "Undo sleep start", and its sleep button read "Woke up", with no sheet opened. The app, opened afterwards from its icon, shows Home reading "Asleep", 1 m, since 3:19 AM ("Asleep, 1 minute, since 3:19 AM"), with no sheet.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Start sleep on the widget logs at once
Given a 4×2 widget, with the baby awake
When the parent taps its Start sleep
Then its status row reads "Sleep started at" the time now, with Undo, spoken "Undo sleep start"
And its sleep button reads "Woke up", and the app's Home reads "Asleep" since that time, without the app having opened a sheet
```

**Test data**

- a fresh US install with baby setup and the welcome tour skipped, the baby awake and nothing logged
- a sleep started at 3:19 AM from the 4×2 widget's Start sleep, still running

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 252,163">

7. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 252,163">

8. 👁 watched, 3.1 s after click at 252,163<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 252,163">

9. 👁 watched, 4.1 s after click at 252,163<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 4.1 s after click at 252,163">

10. 👁 watched, click at 102,390<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 102,390">

11. 👁 watched, 1.1 s after click at 102,390<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 102,390">

12. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 102,390">

13. 👁 watched, 3.1 s after click at 102,390<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 102,390">

**The screen it ended on**, after: click at 252,163

<img src="final.png" width="512" alt="Start sleep on the widget logs at once: the final screen">
