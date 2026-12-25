# WidgetReceipt · a sleep ended within a minute is cancelled on the widget

✅ **Holds.** Tapping the widget's Woke up a few seconds after Start sleep (guard over) made the status row read "Sleep cancelled" with Undo, spoken "Undo sleep cancelled", and the sleep button "Start sleep". Tapping Undo made the sleep run again: the row read "Undone", and the sleep button reads "Woke up" (spoken "Woke up, end sleep, Asleep 1m").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a sleep ended within a minute is cancelled on the widget
Given a sleep started on the widget a few seconds ago, its guard over
When the parent taps its Woke up
Then the status row reads "Sleep cancelled" with Undo, spoken "Undo sleep cancelled", and the sleep button "Start sleep"
And Undo makes the sleep run again: the sleep button reads "Woke up"
```

**Test data**

- a fresh US install with onboarding skipped and the baby awake
- a sleep started on the 4×2 widget, ended a few seconds later with its Woke up (cancelled), then made to run again with Undo

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,429">

4. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 160,429">

5. 👁 watched, click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 288,23">

6. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.2 s after click at 288,23">

7. 👁 watched, click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,712">

8. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,712">

9. 👁 watched, click at 252,163<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 252,163">

10. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 252,163">

11. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 252,163">

12. 👁 watched, click at 252,163<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 252,163">

13. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 252,163">

14. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 252,163">

15. after: click at 359,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 359,712">

16. 👁 watched, 1.1 s after click at 264,82<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 264,82">

17. 👁 watched, 2.1 s after click at 264,82<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 264,82">

18. 👁 watched, 3.1 s after click at 264,82<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 264,82">

**The screen it ended on**, after: click at 264,82

<img src="final.png" width="512" alt="a sleep ended within a minute is cancelled on the widget: the final screen">
