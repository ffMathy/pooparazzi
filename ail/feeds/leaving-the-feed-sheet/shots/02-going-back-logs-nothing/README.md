# LeavingTheFeedSheet · going back logs nothing

✅ **Holds.** After the Back press the Feed sheet is gone. The screen shows Home with the Lamp reading "Last fed" and "No feeds yet". Today still counts 0 feeds, and the screen reader list reads only Home's items (Feed, Diaper, Start sleep), so the sheet closed and nothing was logged.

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

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 264,322<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 264,322">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 174,711<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 174,711">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="going back logs nothing: the final screen">
