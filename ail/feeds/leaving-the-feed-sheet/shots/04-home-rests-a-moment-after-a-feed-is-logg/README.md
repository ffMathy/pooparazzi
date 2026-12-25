# LeavingTheFeedSheet · Home rests a moment after a feed is logged

✅ **Holds.** After Food was logged and the sheet had closed, tapping Feed at once opened nothing: Home stayed showing through four further 0.3 s steps, with still 1 feed logged. Tapping Feed again about 1.2 s later opened the Feed sheet, which now shows "Feed 7:24 PM" with Breast, Bottle, Food and Just the time, above a Lamp reading "Last fed 1 m, 7:23 PM · Food".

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

- one Food feed logged at 7:23 PM through the Feed sheet

**Steps** (7)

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

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
