# LeavingTheFeedSheet · going back logs nothing

✅ **Holds.** With the Feed sheet open, pressing Back once closed it: Home shows again with Feed, Diaper and Start sleep. The Lamp still reads "No feeds yet" and Today shows 0 feeds, so nothing was logged.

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

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 53,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 53,712">

3. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 53,712">

4. 👁 watched, 1.6 s after click at 53,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 53,712">

5. 👁 watched, 2.1 s after click at 53,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 53,712">

**The screen it ended on**, after: click at 53,712

<img src="final.png" width="512" alt="going back logs nothing: the final screen">
