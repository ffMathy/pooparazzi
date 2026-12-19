# LeavingTheFeedSheet · Home rests a moment after a feed is logged

✅ **Holds.** The double tap on the Food row logged a feed: the Lamp read 'just now · Food' and Today went to 2 feeds. Its second tap fell on Feed during the rest, and nothing opened on the watched screens. Tapping Feed again a moment later opened the Feed sheet ('Feed · 11:14 AM' with Breast, Bottle, Food and Just the time). Separately, Home shows 'Couldn't save · Tap to retry'; the scenario doesn't mention it.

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

- two feeds logged with Food at 11:14 AM, the second by a double tap on the Food row

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 159,575<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,575">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. 👁 watched, 0.4 s after double-click at 85,560<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.4 s after double-click at 85,560">

6. 👁 watched, 0.6 s after double-click at 85,560<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after double-click at 85,560">

7. 👁 watched, 0.9 s after double-click at 85,560<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.9 s after double-click at 85,560">

8. 👁 watched, 1.1 s after double-click at 85,560<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after double-click at 85,560">

9. 👁 watched, 1.4 s after double-click at 85,560<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.4 s after double-click at 85,560">

10. 👁 watched, 1.6 s after double-click at 85,560<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after double-click at 85,560">

11. 👁 watched, 1.9 s after double-click at 85,560<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.9 s after double-click at 85,560">

12. 👁 watched, click at 85,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 85,553">

**The screen it ended on**, after: double-click at 85,560

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
