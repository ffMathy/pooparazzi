# WidgetReceipt · a sleep ended within a minute is cancelled on the widget

✅ **Holds.** A few seconds after the sleep started on the 4×2 widget, with the guard over, tapping Woke up made the status row read "Sleep cancelled" with Undo, spoken "Undo sleep cancelled", and the sleep button "Start sleep". After tapping Undo the row reads "Undone" and the sleep button reads "Woke up" with &lt;1m, spoken "Woke up, end sleep, Asleep &lt;1m": the sleep runs again.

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

- a feed logged 3 hours ago (Logs box: feed 3h), so the baby starts awake
- an earlier sleep started and ended on the widget at 9:56–9:57 PM, a first try that was not judged because the clock may have passed 60 s
- a sleep started on the 4×2 widget at 9:57 PM, cancelled a few seconds later with Woke up, then brought back with Undo

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 356,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 356,712">

3. after: click at 160,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,712">

4. after: click at 680,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 680,712">

5. after: click at 785,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 785,712">

6. after: let 4 s pass<br>
   <img src="step-06.png" width="512" alt="step 6: after: let 4 s pass">

7. after: click at 785,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 785,712">

8. after: click at 785,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 785,712">

9. after: click at 252,163<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 252,163">

10. after: click at 785,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 785,712">

11. after: click at 785,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 785,712">

12. after: click at 785,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 785,712">

13. after: click at 785,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 785,712">

**The screen it ended on**, after: click at 785,712

<img src="final.png" width="512" alt="a sleep ended within a minute is cancelled on the widget: the final screen">
