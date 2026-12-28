# LeavingTheFeedSheet · Home rests a moment after a feed is logged

✅ **Holds.** After logging Food (Lamp: "just now", "5:18 PM · Food"), tapping Feed as soon as the sheet had closed opened nothing, and no sheet appeared over the next steps of the 0.3 s step clock. Tapping Feed again about a second later opened the Feed sheet, which now shows "Feed 5:18 PM", Cancel, Breast, Bottle, Food and Just the time.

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

- a feed logged with Food at 5:18 PM through the Feed sheet, on the 0.3 s step clock

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 680,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 680,712">

4. after: click at 680,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 680,712">

5. after: click at 785,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 785,712">

6. after: click at 785,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 785,712">

**The screen it ended on**, after: click at 785,712

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
