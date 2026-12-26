# WidgetReceipt · Start sleep on the widget logs at once

✅ **Holds.** After one tap on Start sleep on the 4×2 widget, its status row read "Sleep started at 8:13 AM" at 8:13 AM, with Undo, spoken "Undo sleep start", and its sleep button read "Woke up". No sheet opened. The app's Home, opened afterwards, reads "Asleep" since 8:13 AM with a "Woke up" button and no sheet.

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

- a fresh US install with nothing logged, the baby awake
- a sleep started at 8:13 AM from the 4×2 widget's Start sleep

**Steps** (19)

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

6. 👁 watched, 0.6 s after click at 252,163<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 252,163">

7. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 252,163">

8. 👁 watched, 1.6 s after click at 252,163<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 252,163">

9. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 252,163">

10. 👁 watched, 2.6 s after click at 252,163<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.6 s after click at 252,163">

11. 👁 watched, 3.1 s after click at 252,163<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 252,163">

12. 👁 watched, 3.6 s after click at 252,163<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.6 s after click at 252,163">

13. 👁 watched, click at 102,390<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 102,390">

14. 👁 watched, 0.6 s after click at 102,390<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 102,390">

15. 👁 watched, 1.1 s after click at 102,390<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 102,390">

16. 👁 watched, 1.6 s after click at 102,390<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 102,390">

17. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 102,390">

18. 👁 watched, 2.6 s after click at 102,390<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.6 s after click at 102,390">

19. 👁 watched, 3.1 s after click at 102,390<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 102,390">

**The screen it ended on**, after: click at 252,163

<img src="final.png" width="512" alt="Start sleep on the widget logs at once: the final screen">
