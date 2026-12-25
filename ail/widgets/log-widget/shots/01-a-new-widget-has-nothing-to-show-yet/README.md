# LogWidget · a new widget has nothing to show yet

✅ **Holds.** On a new install with an unnamed baby, the 4×2 widget at 358 × 208 shows Feed, Diaper and Start sleep with no line under any of them. The status row above the buttons is empty, and the screen reader reads only "Log feed", "Log diaper" and "Start sleep" for it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new widget has nothing to show yet
Given a new install, and a 4×2 widget placed at 358 × 208
Then it shows Feed, Diaper and Start sleep, with no line under any of them
And its status row is empty, as the only baby has no name
```

**Test data**

- a new US install with onboarding skipped: one unnamed baby and nothing logged

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: wait 2 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 2 s">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="a new widget has nothing to show yet: the final screen">
