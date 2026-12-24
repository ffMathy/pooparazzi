# WatchLogged · a log within a minute of falling asleep cancels the sleep

✅ **Holds.** After saving a plain diaper within a minute of starting the sleep, Logged read "Diaper at 7:17 AM" (the time now; Main's clock shows 7:17) over "Sleep cancelled too". Once Logged closed by itself, Main's sleep edge button reads "Start sleep" with no state under it, and the screen reader reads only "Start sleep · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a log within a minute of falling asleep cancels the sleep
Given a sleep started a few seconds ago, its Logged closed
When the parent logs a plain diaper change
Then Logged reads "Diaper at" the time now over "Sleep cancelled too"
And once Logged has closed, the sleep edge button reads "Start sleep" with no state
```

**Test data**

- a fresh install of phone and watch (New: US, with no logs), so no earlier sleep is left
- a sleep started on the watch at 7:17 AM, its Logged closed by itself
- a plain diaper change logged on the watch at 7:17 AM, within a minute of the sleep's start

**Steps** (44)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,480<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,480">

4. after: wait 6 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 6 s">

5. after: click at 227,480<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,480">

6. after: wait 5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 5 s">

7. after: click at 227,376<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,376">

8. 👁 watched, 0.6 s after click at 227,495<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 227,495">

9. 👁 watched, 1.1 s after click at 227,495<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,495">

10. 👁 watched, 1.6 s after click at 227,495<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 227,495">

11. 👁 watched, 2.1 s after click at 227,495<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 227,495">

12. 👁 watched, 2.6 s after click at 227,495<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.6 s after click at 227,495">

13. 👁 watched, 3.1 s after click at 227,495<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 227,495">

14. 👁 watched, 3.6 s after click at 227,495<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.6 s after click at 227,495">

15. 👁 watched, 4.1 s after click at 227,495<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 227,495">

16. 👁 watched, 4.6 s after click at 227,495<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 4.6 s after click at 227,495">

17. 👁 watched, 5.1 s after click at 227,495<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 5.1 s after click at 227,495">

18. 👁 watched, 5.6 s after click at 227,495<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 5.6 s after click at 227,495">

19. 👁 watched, 6.1 s after click at 227,495<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 6.1 s after click at 227,495">

20. 👁 watched, 6.6 s after click at 227,495<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 6.6 s after click at 227,495">

21. 👁 watched, 7.1 s after click at 227,495<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 7.1 s after click at 227,495">

22. 👁 watched, click at 494,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 494,712">

23. after: click at 227,495<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,495">

24. after: click at 957,498<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 957,498">

25. after: click at 359,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 359,712">

26. after: click at 912,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 912,712">

27. after: click at 227,490<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 227,490">

28. after: wait 4.5 s<br>
   <img src="step-28.png" width="512" alt="step 28: after: wait 4.5 s">

29. after: click at 227,376<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 227,376">

30. 👁 watched, 0.6 s after click at 227,495<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 227,495">

31. 👁 watched, 1.1 s after click at 227,495<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 227,495">

32. 👁 watched, 1.6 s after click at 227,495<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.6 s after click at 227,495">

33. 👁 watched, 2.1 s after click at 227,495<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 227,495">

34. 👁 watched, 2.6 s after click at 227,495<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.6 s after click at 227,495">

35. 👁 watched, 3.1 s after click at 227,495<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 3.1 s after click at 227,495">

36. 👁 watched, 3.6 s after click at 227,495<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.6 s after click at 227,495">

37. 👁 watched, 4.1 s after click at 227,495<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 4.1 s after click at 227,495">

38. 👁 watched, 4.6 s after click at 227,495<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 4.6 s after click at 227,495">

39. 👁 watched, 5.1 s after click at 227,495<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 5.1 s after click at 227,495">

40. 👁 watched, 5.6 s after click at 227,495<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 5.6 s after click at 227,495">

41. 👁 watched, 6.1 s after click at 227,495<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 6.1 s after click at 227,495">

42. 👁 watched, 6.6 s after click at 227,495<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 6.6 s after click at 227,495">

43. 👁 watched, 7.1 s after click at 227,495<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 7.1 s after click at 227,495">

44. 👁 watched, 7.6 s after click at 227,495<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 7.6 s after click at 227,495">

**The screen it ended on**, after: click at 227,495

<img src="final.png" width="512" alt="a log within a minute of falling asleep cancels the sleep: the final screen">
