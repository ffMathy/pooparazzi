# WidgetReceipt · a sleep ended within a minute is cancelled on the widget

✅ **Holds.** About 3.4 s after Start sleep (guard over), one tap on Woke up made the 4×2 widget's row read "Sleep cancelled" with Undo, spoken "Undo sleep cancelled", and the sleep button "Start sleep". Tapping Undo then made the sleep run again: the row now reads "Undone" and the sleep button reads "Woke up" with "&lt;1m", spoken "Woke up, end sleep, Asleep &lt;1m".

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

- a fresh US install with the baby setup and intro skipped, baby awake
- a sleep started on the 4×2 widget at 8:21 AM, cancelled about 3.4 s later with Woke up, then restored with Undo

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,429">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 288,23">

9. after: click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,712">

10. after: click at 710,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 710,712">

11. after: click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 830,712">

12. after: click at 252,163<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 252,163">

13. after: click at 830,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="a sleep ended within a minute is cancelled on the widget: the final screen">
