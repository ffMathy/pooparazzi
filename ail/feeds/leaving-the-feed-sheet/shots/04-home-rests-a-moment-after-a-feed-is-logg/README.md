# LeavingTheFeedSheet · Home rests a moment after a feed is logged

✅ **Holds.** The double tap's first tap logged Food: Home reads "just now · 12:23 PM · Food" and Today shows 1 feed. Its second tap, landing on Feed at once, opened nothing. A second later, tapping Feed opened the Feed sheet ("Feed 12:23 PM" with Breast, Bottle, Food, Just the time).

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

- a feed logged with Food at 12:23 PM

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. 👁 watched, 0.4 s after double-click at 85,565<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.4 s after double-click at 85,565">

5. 👁 watched, 0.6 s after double-click at 85,565<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after double-click at 85,565">

6. 👁 watched, 0.9 s after double-click at 85,565<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.9 s after double-click at 85,565">

7. 👁 watched, 1.1 s after double-click at 85,565<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after double-click at 85,565">

8. 👁 watched, 1.4 s after double-click at 85,565<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.4 s after double-click at 85,565">

9. 👁 watched, click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 85,553">

10. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 85,553">

11. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 85,553">

12. 👁 watched, 1.6 s after click at 85,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 85,553">

**The screen it ended on**, after: double-click at 85,565

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
