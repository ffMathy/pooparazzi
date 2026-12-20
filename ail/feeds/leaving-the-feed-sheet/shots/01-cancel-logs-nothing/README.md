# LeavingTheFeedSheet · cancel logs nothing

✅ **Holds.** After tapping Cancel the sheet closed and the Lamp read "No feeds yet". Tapping Feed right away opened the sheet again at once: it now shows "Feed 00:18" with Breast, Bottle, Food and Just the time. The Lamp behind it still reads "Last fed" and "No feeds yet", so the Cancel logged nothing.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancel logs nothing
Given the Feed sheet opened now
When the parent taps Cancel
Then the sheet closes and the Lamp still reads "No feeds yet"
And Feed opens the sheet again at once
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 439,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 439,712">

4. after: click at 159,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,429">

5. after: click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,22">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 264,322<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 264,322">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
