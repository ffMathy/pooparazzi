# BreastFeed · logging a breast feed with no side

✅ **Holds.** After one tap on Log feed with nothing ticked ("No side"), the sheet closed and the Lamp reads "Last fed" over "1 m", with "10:54 PM · Breast" under it. The screen reader says "Last feed, breast, 1 minute ago, at 10:54 PM", and the app's sync line shows 10:55 PM, so 1 clock minute since the feed is right.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with no side
Given the Breast step with nothing ticked
When the parent taps Log feed
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Breast"
```

**Test data**

- a new US install with no feeds, onboarding skipped
- one breast feed at 10:54 PM with no side ticked

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 159,431<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,431">

4. 👁 watched, 1.1 s after click at 233,648<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 233,648">

5. 👁 watched, 2.1 s after click at 233,648<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 233,648">

6. 👁 watched, click at 204,27<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 204,27">

7. 👁 watched, 1.1 s after click at 204,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 204,27">

8. 👁 watched, click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 359,712">

9. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 4.1 s after click at 359,712">

10. 👁 watched, click at 159,429<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,429">

11. 👁 watched, 1.6 s after click at 159,429<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 159,429">

12. 👁 watched, click at 288,23<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 288,23">

13. 👁 watched, 1.7 s after click at 288,23<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.7 s after click at 288,23">

14. 👁 watched, click at 85,553<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 85,553">

15. 👁 watched, 1.6 s after click at 85,553<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 85,553">

16. 👁 watched, click at 159,431<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 159,431">

17. 👁 watched, 1.1 s after click at 159,431<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 159,431">

18. 👁 watched, click at 233,648<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 233,648">

19. 👁 watched, 1.1 s after click at 233,648<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 233,648">

20. 👁 watched, 2.1 s after click at 233,648<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 233,648">

21. 👁 watched, 3.1 s after click at 233,648<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.1 s after click at 233,648">

**The screen it ended on**, after: click at 233,648

<img src="final.png" width="512" alt="logging a breast feed with no side: the final screen">
