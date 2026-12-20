# LeavingTheFeedSheet · Home rests a moment after a feed is logged

✅ **Holds.** Right after Food was logged, tapping Feed at once opened nothing: the 5 watched screens after step 10 show Home with no sheet. About a second later (stepped clock, 0.3 s a step, after two waits), tapping Feed opened the sheet. The screen shows the 'Feed · 2:37 AM' bottom sheet with Cancel, the nudges and Breast/Bottle/Food/Just the time.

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

- feeds logged with Food from the Feed sheet (Home reads 'Today: 2 feeds', last fed 'just now, 2:37 AM · Food')

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 787,711<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 787,711">

4. after: click at 918,711<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 918,711">

5. after: click at 787,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 787,711">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 159,575<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,575">

8. after: click at 159,575<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,575">

9. 👁 watched, 0.4 s after click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.4 s after click at 85,553">

10. 👁 watched, 0.7 s after click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.7 s after click at 85,553">

11. 👁 watched, 1 s after click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1 s after click at 85,553">

12. 👁 watched, 1.3 s after click at 85,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.3 s after click at 85,553">

13. 👁 watched, click at 85,553<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 85,553">

14. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 85,553">

15. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 85,553">

16. 👁 watched, 1.6 s after click at 85,553<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 85,553">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="Home rests a moment after a feed is logged: the final screen">
