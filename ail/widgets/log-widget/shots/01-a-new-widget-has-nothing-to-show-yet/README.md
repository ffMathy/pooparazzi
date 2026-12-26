# LogWidget · a new widget has nothing to show yet

✅ **Holds.** On a new install (no logs, one unnamed baby), the 4×2 widget at 358 × 208 shows Feed, Diaper and Start sleep, each with only its icon and label and no line under it. The status row above the buttons is empty, and the screen reader list goes straight from the widget's title to "Log feed", "Log diaper" and "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new widget has nothing to show yet
Given a new install, and a 4×2 widget placed at 358 × 208
Then it shows Feed, Diaper and Start sleep, with no line under any of them
And its status row is empty, as the only baby has no name
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="a new widget has nothing to show yet: the final screen">
