# LogWidget · a new widget has nothing to show yet

✅ **Holds.** On a new install with an unnamed baby and nothing logged, the 4×2 widget at 358 × 208 shows Feed, Diaper and Start sleep with only an icon and label each and no line under any of them. The status row above the buttons is empty, and the screen reader list reads only "Log feed", "Log diaper" and "Start sleep" for the widget.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new widget has nothing to show yet
Given a new install, and a 4×2 widget placed at 358 × 208
Then it shows Feed, Diaper and Start sleep, with no line under any of them
And its status row is empty, as the only baby has no name
```

**Test data**

- a fresh US install with no logs, the baby's name skipped ("Skip for now") and the welcome tour skipped

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,453<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,453">

3. after: click at 357,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 357,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="a new widget has nothing to show yet: the final screen">
