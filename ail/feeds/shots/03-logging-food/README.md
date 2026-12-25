# Feeds · logging food

✅ **Holds.** With the Feed sheet at "10:33 PM · was 10:48 PM", tapping Food closed the sheet and no receipt appeared in any watched screen. The Lamp reads "Last fed" 15 m with "10:33 PM · Food", and Today shows 1 feed.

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

- a fresh US app with onboarding skipped and nothing logged
- a food feed at 10:33 PM, logged from the Feed sheet opened at 10:48 PM and nudged back once with −15m

**Steps** (37)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,429">

6. 👁 watched, click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 288,23">

7. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 288,23">

8. 👁 watched, click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 85,553">

9. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 85,553">

10. 👁 watched, click at 52,372<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 52,372">

11. 👁 watched, 0.6 s after click at 52,372<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 52,372">

12. 👁 watched, 1.1 s after click at 52,372<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 52,372">

13. after: click at 359,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 359,712">

14. 👁 watched, 0.6 s after click at 98,576<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 98,576">

15. 👁 watched, 1.1 s after click at 98,576<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 98,576">

16. 👁 watched, 1.6 s after click at 98,576<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 98,576">

17. 👁 watched, 2.1 s after click at 98,576<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 98,576">

18. 👁 watched, 2.6 s after click at 98,576<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.6 s after click at 98,576">

19. 👁 watched, click at 711,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 711,712">

20. after: click at 98,576<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 98,576">

21. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 4.1 s after click at 359,712">

22. 👁 watched, click at 160,429<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 160,429">

23. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 160,429">

24. 👁 watched, click at 288,23<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 288,23">

25. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.2 s after click at 288,23">

26. 👁 watched, click at 711,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 711,712">

27. after: click at 359,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 359,712">

28. 👁 watched, 0.9 s after click at 85,553<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.9 s after click at 85,553">

29. 👁 watched, click at 52,372<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 52,372">

30. 👁 watched, 0.8 s after click at 52,372<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.8 s after click at 52,372">

31. 👁 watched, 1.5 s after click at 52,372<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.5 s after click at 52,372">

32. after: click at 85,553<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 85,553">

33. 👁 watched, 0.9 s after click at 98,576<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.9 s after click at 98,576">

34. 👁 watched, 1.8 s after click at 98,576<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.8 s after click at 98,576">

35. 👁 watched, 2.7 s after click at 98,576<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.7 s after click at 98,576">

36. 👁 watched, 3.5 s after click at 98,576<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.5 s after click at 98,576">

37. 👁 watched, 4.4 s after click at 98,576<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 4.4 s after click at 98,576">

**The screen it ended on**, after: click at 98,576

<img src="final.png" width="512" alt="logging food: the final screen">
