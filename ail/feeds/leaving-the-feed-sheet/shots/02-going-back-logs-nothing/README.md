# LeavingTheFeedSheet · going back logs nothing

✅ **Holds.** After one press of Back with the Feed sheet open, the sheet is gone and Home shows again. The Lamp reads "Last fed", a dash and "No feeds yet", and Today shows 0 feeds, so nothing was logged.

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

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="going back logs nothing: the final screen">
