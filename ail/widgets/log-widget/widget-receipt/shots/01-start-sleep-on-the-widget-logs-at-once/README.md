# WidgetReceipt · Start sleep on the widget logs at once

✅ **Holds.** After one tap on the 4×2 widget's Start sleep, its status row read "Sleep started at 6:25 AM" (the time then) with Undo, spoken "Undo sleep start", and its sleep button read "Woke up"; no app sheet opened. The app's Home now reads "Asleep", "just now", since 6:25 AM, with no sheet open.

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

- a sleep started at 6:25 AM with the 4×2 widget's Start sleep, on a baby that was awake with nothing logged

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,712">

3. 👁 watched, 0.6 s after click at 252,164<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 252,164">

4. 👁 watched, 1.1 s after click at 252,164<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 252,164">

5. 👁 watched, 1.6 s after click at 252,164<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 252,164">

6. 👁 watched, 2.1 s after click at 252,164<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 252,164">

7. 👁 watched, 2.6 s after click at 252,164<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.6 s after click at 252,164">

8. 👁 watched, 3.1 s after click at 252,164<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 252,164">

9. 👁 watched, 3.6 s after click at 252,164<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.6 s after click at 252,164">

10. 👁 watched, click at 102,390<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 102,390">

11. 👁 watched, 0.6 s after click at 102,390<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 102,390">

12. 👁 watched, 1.2 s after click at 102,390<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.2 s after click at 102,390">

13. 👁 watched, 1.6 s after click at 102,390<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 102,390">

14. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 102,390">

15. 👁 watched, 2.6 s after click at 102,390<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.6 s after click at 102,390">

16. 👁 watched, 3.1 s after click at 102,390<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 102,390">

**The screen it ended on**, after: click at 252,164

<img src="final.png" width="512" alt="Start sleep on the widget logs at once: the final screen">
