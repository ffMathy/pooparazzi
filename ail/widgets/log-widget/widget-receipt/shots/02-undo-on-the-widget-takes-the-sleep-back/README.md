# WidgetReceipt · Undo on the widget takes the sleep back

✅ **Holds.** After tapping Undo on the 4×2 widget, its status row read "Undone" and the sleep button "Start sleep"; after two seconds passed, the status row is empty again and the button still reads "Start sleep".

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

- a leftover running sleep, ended first from the widget so the baby was awake
- a sleep started on the 4×2 widget ("Sleep started at 9:51 PM"), then taken back with Undo

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 161,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 161,712">

3. after: click at 252,163<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 252,163">

4. after: let 15 s pass<br>
   <img src="step-04.png" width="512" alt="step 4: after: let 15 s pass">

5. after: click at 679,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 679,712">

6. after: click at 784,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 784,712">

7. after: click at 784,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 784,712">

**The screen it ended on**, after: let 2 s pass

<img src="final.png" width="512" alt="Undo on the widget takes the sleep back: the final screen">
