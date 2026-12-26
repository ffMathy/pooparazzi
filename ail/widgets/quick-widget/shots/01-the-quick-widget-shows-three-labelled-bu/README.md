# QuickWidget · the quick widget shows three labelled buttons

✅ **Holds.** The widget placed at 260 × 100 shows three labelled buttons, "Feed", "Diaper" and "Start sleep", with no times on it; the screen reader list under "Feed, diaper and sleep widget · 260 × 100" reads "Log feed", "Log diaper" and "Start sleep", each a button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the quick widget shows three labelled buttons
Given a 3×1 widget placed at 260 × 100
Then it shows Feed, Diaper and Start sleep, spoken "Log feed", "Log diaper" and "Start sleep", with no times
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="the quick widget shows three labelled buttons: the final screen">
