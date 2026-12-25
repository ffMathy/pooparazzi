# WidgetReceipt · a sleep ended within a minute is cancelled on the widget

✅ **Holds.** After tapping Woke up on the 4×2 widget within a minute of starting the sleep (guard over), the status row read "Sleep cancelled" with Undo, spoken "Undo sleep cancelled", and the sleep button read "Start sleep". After tapping Undo, the row read "Undone" and the sleep button reads "Woke up" again, spoken "Woke up, end sleep, Asleep 1m", so the sleep is running again.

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
- a sleep started on the 4×2 widget, ended a few seconds later with its Woke up (cancelled), then restored with Undo

**Steps** (14)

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

8. 👁 watched, click at 252,163<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 252,163">

9. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 252,163">

10. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 252,163">

11. after: click at 252,163<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 252,163">

12. 👁 watched, 1.1 s after click at 265,82<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 265,82">

13. 👁 watched, 2.1 s after click at 265,82<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 265,82">

14. 👁 watched, 3.1 s after click at 265,82<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 265,82">

**The screen it ended on**, after: click at 265,82

<img src="final.png" width="512" alt="a sleep ended within a minute is cancelled on the widget: the final screen">
