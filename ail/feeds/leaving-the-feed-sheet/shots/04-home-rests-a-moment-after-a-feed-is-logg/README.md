# LeavingTheFeedSheet · Home rests a moment after a feed is logged

✅ **Holds.** After logging Food the sheet closed and the Lamp read "Last fed · just now · 6:55 PM · Food". The tap on Feed made at once opened nothing. After about a second more (three 0.3 s steps), tapping Feed opened the Feed sheet, which shows "Feed 6:55 PM" with Cancel and Breast, Bottle, Food and Just the time.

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

- a feed logged with Food at 6:55 PM on a fresh US install

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 787,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 787,712">

4. after: click at 787,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 787,712">

5. after: click at 917,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 917,712">

6. 👁 watched, 0.7 s after click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.7 s after click at 85,553">

7. 👁 watched, 1.2 s after click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.2 s after click at 85,553">

8. 👁 watched, 1.7 s after click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.7 s after click at 85,553">

9. after: click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 85,553">

10. 👁 watched, 0.6 s after click at 917,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 917,712">

11. 👁 watched, 1.1 s after click at 917,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 917,712">

12. 👁 watched, 1.6 s after click at 917,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 917,712">

**The screen it ended on**, after: click at 917,712

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
