# BreastFeed · logging a breast feed with its order

❌ **Does not hold.** After tapping Log feed (sheet at 11:03 PM, was 11:23 PM, order "Left → Right"), the sheet closes and no receipt follows, but the Lamp still reads "Last fed", "–", "No feeds yet" and Today shows "0 feeds" for the 6 seconds watched. The spec says the Lamp reads "Last fed" 20 minutes ago, with the feed's time and "Left → Right". A first try at 11:02 PM gave the same result, and History then showed "Nothing logged on this day".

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

- a new US install with the baby onboarding and welcome tour skipped, and no feeds
- a breast feed nudged back 20 minutes to 11:02 PM, Left then Right ticked, Log feed tapped: no feed appeared
- the same again at 11:03 PM, Left then Right ticked, Log feed tapped: no feed appeared

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: wait 10 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 10 s">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 52,372<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,372">

8. after: click at 195,372<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 195,372">

9. after: click at 160,431<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,431">

10. after: click at 86,566<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 86,566">

11. after: click at 231,566<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 231,566">

12. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 233,647">

13. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 233,647">

14. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 233,647">

15. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 233,647">

16. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.6 s after click at 233,647">

17. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 233,647">

18. 👁 watched, 3.6 s after click at 233,647<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.6 s after click at 233,647">

19. 👁 watched, 4.1 s after click at 233,647<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 233,647">

20. 👁 watched, 4.6 s after click at 233,647<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.6 s after click at 233,647">

21. 👁 watched, click at 204,26<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 204,26">

22. after: click at 233,647<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 233,647">

23. after: wait 2 s<br>
   <img src="step-23.png" width="512" alt="step 23: after: wait 2 s">

24. 👁 watched, 1.1 s after click at 26,27<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 26,27">

25. 👁 watched, 2.2 s after click at 26,27<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.2 s after click at 26,27">

26. 👁 watched, click at 85,553<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 85,553">

27. after: click at 26,27<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 26,27">

28. after: click at 52,372<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 52,372">

29. after: click at 195,372<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 195,372">

30. after: click at 160,431<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 160,431">

31. after: click at 86,566<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 86,566">

32. after: click at 231,566<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 231,566">

33. 👁 watched, 0.7 s after click at 233,647<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.7 s after click at 233,647">

34. 👁 watched, 1.3 s after click at 233,647<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.3 s after click at 233,647">

35. 👁 watched, 1.9 s after click at 233,647<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.9 s after click at 233,647">

36. 👁 watched, 2.5 s after click at 233,647<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.5 s after click at 233,647">

37. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 3.1 s after click at 233,647">

38. 👁 watched, 3.7 s after click at 233,647<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.7 s after click at 233,647">

39. 👁 watched, 4.3 s after click at 233,647<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 4.3 s after click at 233,647">

40. 👁 watched, 4.9 s after click at 233,647<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 4.9 s after click at 233,647">

41. 👁 watched, 5.5 s after click at 233,647<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 5.5 s after click at 233,647">

42. 👁 watched, 6.1 s after click at 233,647<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 6.1 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="logging a breast feed with its order: the final screen">
