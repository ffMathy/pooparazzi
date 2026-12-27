# QuickWidget · the quick widget shows three labelled buttons

✅ **Holds.** The 3×1 widget at 260 × 100 shows three buttons labelled "Feed", "Diaper" and "Start sleep", with no times on any of them (the 4×2 above it does show "just now" and "&lt;1m"). Under "Feed, diaper and sleep widget · 260 × 100" the screen reader list reads "Log feed · button", "Log diaper · button" and "Start sleep · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the quick widget shows three labelled buttons
Given a 3×1 widget placed at 260 × 100
Then it shows Feed, Diaper and Start sleep, spoken "Log feed", "Log diaper" and "Start sleep", with no times
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: scroll down at 600,110<br>
   <img src="step-02.png" width="512" alt="step 2: after: scroll down at 600,110">

**The screen it ended on**, after: scroll up at 600,110

<img src="final.png" width="512" alt="the quick widget shows three labelled buttons: the final screen">
