# CoverWidget · the cover widget shows the three buttons

✅ **Holds.** The widget labelled "Cover screen widget · 352 × 339" shows three stacked rows, Feed, Diaper and Start sleep, and the screen reader list under "Cover screen widget · 352 × 339" reads "Log feed · button", "Log diaper · button" and "Start sleep · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the cover widget shows the three buttons
Given a cover-screen widget at 352 × 339
Then it shows Feed, Diaper and Start sleep, spoken "Log feed", "Log diaper" and "Start sleep"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,712">

3. after: scroll down at 160,540<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 160,540">

**The screen it ended on**, after: scroll down at 500,120

<img src="final.png" width="512" alt="the cover widget shows the three buttons: the final screen">
