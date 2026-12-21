# LeavingTheFeedSheet · Home rests a moment after a feed is logged

✅ **Holds.** Right after Food was logged (Lamp reads "Last fed just now, 6:13 AM · Food"), tapping Feed about 0.3 s after the sheet closed opened nothing, the screen stayed on Home. A tap about 0.9 s after the close opened the Feed sheet ("Feed 6:13 AM" with Breast, Bottle, Food and Just the time), as this screen shows.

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

- a feed logged with Food at 6:13 AM (Today shows 2 feeds, one also logged in an earlier try)

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 159,575<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,575">

4. 👁 watched, 0.4 s after click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.4 s after click at 85,553">

5. 👁 watched, 0.7 s after click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.7 s after click at 85,553">

6. 👁 watched, 1 s after click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1 s after click at 85,553">

7. 👁 watched, 1.3 s after click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 85,553">

8. 👁 watched, click at 264,322<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 264,322">

9. after: click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 85,553">

10. after: click at 788,711<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 788,711">

11. after: click at 788,711<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 788,711">

12. after: click at 917,711<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 917,711">

13. after: click at 917,711<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 917,711">

**The screen it ended on**, after: click at 917,711

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
