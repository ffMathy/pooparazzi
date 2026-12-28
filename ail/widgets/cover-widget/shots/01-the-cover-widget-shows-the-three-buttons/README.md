# CoverWidget · the cover widget shows the three buttons

✅ **Holds.** The Cover screen widget at 352 × 339 shows three stacked buttons, Feed (with 3h 02m), Diaper and Start sleep. The screen reader list under it reads "Log feed, Last feed 3 hours 2 minutes ago · button", "Log diaper · button" and "Start sleep · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the cover widget shows the three buttons
Given a cover-screen widget at 352 × 339
Then it shows Feed, Diaper and Start sleep, spoken "Log feed", "Log diaper" and "Start sleep"
```

**Test data**

- a feed logged 3 hours before the phone's start time (Sun 27 Dec 19:01), already in the app from the Logs box

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,712">

3. after: scroll down at 160,560<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 160,560">

**The screen it ended on**, after: scroll down at 600,110

<img src="final.png" width="512" alt="the cover widget shows the three buttons: the final screen">
