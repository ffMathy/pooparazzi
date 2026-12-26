# Feeds · logging food

✅ **Holds.** With the Feed sheet opened at 2:41 PM and nudged to 2:26 PM with −15m, tapping Food closed the sheet and no receipt followed, also after a further clock step. The Lamp reads "Last fed", 15 m, "2:26 PM · Food" (spoken "Last feed, food, 15 minutes ago, at 2:26 PM"), and Today shows 1 feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging food
Given the Feed sheet opened now, nudged back 15 minutes with −15m
When the parent taps Food
Then the sheet closes and no receipt follows
And the Lamp reads "Last fed" 15 minutes ago, with the feed's time and "Food"
And Today counts 1 feed
```

**Test data**

- a fresh US install with onboarding skipped and nothing logged
- one food feed logged at 2:26 PM, from a sheet opened at 2:41 PM and nudged back 15 minutes with −15m

**Steps** (29)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,372">

5. 👁 watched, 0.6 s after click at 160,576<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 160,576">

6. 👁 watched, 1.1 s after click at 160,576<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,576">

7. 👁 watched, 1.6 s after click at 160,576<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 160,576">

8. 👁 watched, 2.1 s after click at 160,576<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 160,576">

9. 👁 watched, 2.6 s after click at 160,576<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 160,576">

10. 👁 watched, click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 359,712">

11. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 359,712">

12. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 6.1 s after click at 359,712">

13. 👁 watched, click at 160,429<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 160,429">

14. after: click at 160,576<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 160,576">

15. after: click at 288,23<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 288,23">

16. after: click at 710,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 710,712">

17. after: click at 830,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 830,712">

18. after: click at 830,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 830,712">

19. 👁 watched, 0.6 s after click at 160,576<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 160,576">

20. 👁 watched, 1.1 s after click at 160,576<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 160,576">

21. 👁 watched, 1.6 s after click at 160,576<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 160,576">

22. 👁 watched, 2.1 s after click at 160,576<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 160,576">

23. 👁 watched, 2.6 s after click at 160,576<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after click at 160,576">

24. 👁 watched, click at 830,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 830,712">

25. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 830,712">

26. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 830,712">

27. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 830,712">

28. 👁 watched, 2.1 s after click at 830,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 830,712">

29. 👁 watched, 2.6 s after click at 830,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.6 s after click at 830,712">

**The screen it ended on**, after: click at 160,576

<img src="final.png" width="512" alt="logging food: the final screen">
