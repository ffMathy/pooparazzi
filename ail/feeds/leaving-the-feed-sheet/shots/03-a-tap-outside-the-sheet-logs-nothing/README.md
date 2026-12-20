# LeavingTheFeedSheet · a tap outside the sheet logs nothing

✅ **Holds.** After tapping the dimmed Home above the Feed sheet, the sheet closed. Home is undimmed, and the screen reader list no longer lists a sheet. The Lamp still reads "Last fed" / "No feeds yet" and Today shows 0 feeds, so nothing was logged.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a tap outside the sheet logs nothing
Given the Feed sheet opened now
When the parent taps the dimmed Home above it
Then the sheet closes and the Lamp still reads "No feeds yet"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 160,200<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,200">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a tap outside the sheet logs nothing: the final screen">
