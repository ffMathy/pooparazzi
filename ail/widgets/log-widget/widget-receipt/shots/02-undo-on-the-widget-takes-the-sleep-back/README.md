# WidgetReceipt · Undo on the widget takes the sleep back

✅ **Holds.** After tapping Undo on the 4×2 widget, its status row read "Undone" and its sleep button "Start sleep" (watched screens from 0.6 s to 2.6 s). By 3.1 s, about two seconds after the notice appeared, the status row was empty again, and it stayed empty with the button still reading "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Undo on the widget takes the sleep back
Given a sleep just started on the widget
When the parent taps Undo on the widget
Then the status row reads "Undone" and the sleep button "Start sleep"
And two seconds later the status row is empty again
```

**Test data**

- a fresh US install with onboarding skipped, baby awake
- a sleep started with the 4×2 widget's Start sleep at about 3:20 AM, then undone on the widget

**Steps** (15)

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

6. after: click at 252,163<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 252,163">

7. 👁 watched, 0.6 s after click at 264,82<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 264,82">

8. 👁 watched, 1.1 s after click at 264,82<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 264,82">

9. 👁 watched, 1.6 s after click at 264,82<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 264,82">

10. 👁 watched, 2.1 s after click at 264,82<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 264,82">

11. 👁 watched, 2.6 s after click at 264,82<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 264,82">

12. 👁 watched, 3.1 s after click at 264,82<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 264,82">

13. 👁 watched, 3.6 s after click at 264,82<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.6 s after click at 264,82">

14. 👁 watched, 4.1 s after click at 264,82<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 4.1 s after click at 264,82">

15. 👁 watched, 4.6 s after click at 264,82<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.6 s after click at 264,82">

**The screen it ended on**, after: click at 264,82

<img src="final.png" width="512" alt="Undo on the widget takes the sleep back: the final screen">
