# LeavingTheFeedSheet · Home rests a moment after a feed is logged

✅ **Holds.** After Food was logged and the sheet had just closed, tapping Feed at once opened nothing, and nothing opened late over the next four 0.3 s steps. Tapping Feed again after that second opened the Feed sheet, now on screen ("Feed, 5:28 AM" with Breast, Bottle, Food, Just the time), over a Home that reads "Last fed just now, 5:28 AM · Food".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Home rests a moment after a feed is logged
Given a feed logged with Food a moment ago
When the parent taps Feed again at once
Then nothing opens
And a second later Feed opens the sheet
```

**Test data**

- a feed logged with Food at 5:28 AM, through the Feed sheet

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 710,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 710,712">

4. after: click at 710,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 710,712">

5. after: click at 830,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 830,712">

6. after: click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
