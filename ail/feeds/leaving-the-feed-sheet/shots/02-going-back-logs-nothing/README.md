# LeavingTheFeedSheet · going back logs nothing

✅ **Holds.** After pressing Back once with the Feed sheet open, the sheet closed and Home is shown. The Lamp still reads "No feeds yet" (the screen reader list says "Last fed, No feeds yet") and Today shows 0 feeds.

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

**The screen it ended on**, after: click at 53,712

<img src="final.png" width="512" alt="going back logs nothing: the final screen">
