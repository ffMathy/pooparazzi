# BreastFeed · logging a breast feed with its order

✅ **Holds.** After tapping Log feed the sheet closed and no receipt appeared on any of the screens watched for 5 seconds. The Lamp reads "Last fed", "20 m" and "3:42 AM · Left → Right", matching the feed time of 4:02 AM nudged back 20 minutes.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with its order
Given a new install with no feeds, and the Breast step of a sheet nudged back 20 minutes, with Left and then Right ticked
When the parent taps Log feed
Then the sheet closes and no receipt follows
And the Lamp reads "Last fed" 20 minutes ago, with the feed's time and "Left → Right"
```

**Test data**

- a new US install with no feeds logged
- a breast feed at 3:42 AM (sheet opened at 4:02 AM, nudged back 15 and 5 minutes), with Left and then Right ticked

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,429">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 288,23">

9. after: click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 85,553">

10. after: click at 52,372<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 52,372">

11. after: click at 203,372<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 203,372">

12. after: click at 160,431<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,431">

13. after: click at 87,566<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 87,566">

14. after: click at 231,566<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 231,566">

15. 👁 watched, 0.6 s after click at 234,648<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 234,648">

16. 👁 watched, 1.1 s after click at 234,648<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 234,648">

17. 👁 watched, 1.6 s after click at 234,648<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 234,648">

18. 👁 watched, 2.1 s after click at 234,648<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 234,648">

19. 👁 watched, 2.6 s after click at 234,648<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.6 s after click at 234,648">

20. 👁 watched, 3.1 s after click at 234,648<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after click at 234,648">

21. 👁 watched, 3.6 s after click at 234,648<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.6 s after click at 234,648">

22. 👁 watched, 4.1 s after click at 234,648<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 4.1 s after click at 234,648">

23. 👁 watched, 4.6 s after click at 234,648<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 4.6 s after click at 234,648">

24. 👁 watched, 5.1 s after click at 234,648<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 5.1 s after click at 234,648">

**The screen it ended on**, after: click at 234,648

<img src="final.png" width="512" alt="logging a breast feed with its order: the final screen">
