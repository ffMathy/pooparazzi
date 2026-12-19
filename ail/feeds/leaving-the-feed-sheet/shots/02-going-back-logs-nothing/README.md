# LeavingTheFeedSheet · going back logs nothing

✅ **Holds.** After pressing Back once with the Feed sheet open, the sheet is gone and Home shows again. The Lamp reads "Last fed" over "No feeds yet", and Today shows 0 feeds, so nothing was logged.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back logs nothing
Given the Feed sheet opened now
When the parent goes back
Then the sheet closes and the Lamp still reads "No feeds yet"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 173,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 173,711">

3. after: click at 85,552<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,552">

**The screen it ended on**, after: click at 173,711

<img src="final.png" width="512" alt="going back logs nothing: the final screen">
