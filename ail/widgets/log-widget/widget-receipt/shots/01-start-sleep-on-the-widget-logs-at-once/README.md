# WidgetReceipt · Start sleep on the widget logs at once

✅ **Holds.** After one tap on the 4×2 widget's Start sleep, its status row read "Sleep started at 11:49 AM" (the time now) with Undo, spoken "Undo sleep start", and its sleep button read "Woke up", with no sheet opened. The app's Home, opened afterwards, reads "Asleep", "just now", since 11:49 AM, with a "Woke up" button and no sheet.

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

- typed “sleep 3h to 1h”
- a fresh US install with one logged sleep from 3 hours ago to 1 hour ago (08:49 to 10:49), so the baby was awake
- a sleep started from the 4×2 widget at 11:49 AM

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3h to 1h” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3h to 1h” at 630,490">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,712">

5. 👁 watched, 0.6 s after click at 252,164<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 252,164">

6. 👁 watched, 1.1 s after click at 252,164<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 252,164">

7. 👁 watched, 1.6 s after click at 252,164<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 252,164">

8. 👁 watched, 2.1 s after click at 252,164<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 252,164">

9. 👁 watched, 2.6 s after click at 252,164<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 252,164">

10. 👁 watched, 3.1 s after click at 252,164<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 252,164">

11. 👁 watched, 3.6 s after click at 252,164<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.6 s after click at 252,164">

12. 👁 watched, click at 102,395<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 102,395">

**The screen it ended on**, after: click at 252,164

<img src="final.png" width="512" alt="Start sleep on the widget logs at once: the final screen">
