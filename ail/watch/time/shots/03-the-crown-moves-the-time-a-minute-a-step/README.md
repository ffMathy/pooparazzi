# WatchTime · the crown moves the time a minute a step

✅ **Holds.** From "Feed" at 7:23 AM, three crown steps anticlockwise made Time read "Feed · −3m" over 7:20 AM; one step clockwise then made it read "Feed · −2m" over 7:21 AM, 2 minutes before the clock's 7:23.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged on the watch at 7:23 AM, with Time opened from its Logged

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.3 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.3 s">

3. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.5 s after click at 227,484">

4. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.9 s after click at 227,484">

5. 👁 watched, click at 227,382<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 227,382">

6. 👁 watched, 0.5 s after click at 227,382<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.5 s after click at 227,382">

7. 👁 watched, 0.9 s after click at 227,382<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.9 s after click at 227,382">

8. 👁 watched, click at 227,382<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 227,382">

9. 👁 watched, 0.5 s after click at 227,382<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.5 s after click at 227,382">

10. 👁 watched, 0.9 s after click at 227,382<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.9 s after click at 227,382">

11. 👁 watched, scroll up at 227,400<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, scroll up at 227,400">

12. 👁 watched, 0.5 s after scroll up at 227,400<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.5 s after scroll up at 227,400">

13. 👁 watched, 0.9 s after scroll up at 227,400<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.9 s after scroll up at 227,400">

14. 👁 watched, scroll down at 227,400<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, scroll down at 227,400">

15. 👁 watched, 0.5 s after scroll down at 227,400<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.5 s after scroll down at 227,400">

16. 👁 watched, 0.9 s after scroll down at 227,400<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.9 s after scroll down at 227,400">

17. 👁 watched, scroll up at 227,400<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, scroll up at 227,400">

18. 👁 watched, 0.5 s after scroll up at 227,400<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.5 s after scroll up at 227,400">

19. 👁 watched, 0.9 s after scroll up at 227,400<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.9 s after scroll up at 227,400">

20. 👁 watched, scroll down at 227,400<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, scroll down at 227,400">

21. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after scroll down at 227,400">

22. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after scroll down at 227,400">

23. 👁 watched, 1.6 s after scroll down at 227,400<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after scroll down at 227,400">

24. 👁 watched, 2.1 s after scroll down at 227,400<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after scroll down at 227,400">

25. 👁 watched, 2.6 s after scroll down at 227,400<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.6 s after scroll down at 227,400">

26. 👁 watched, scroll up at 227,400<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, scroll up at 227,400">

27. 👁 watched, 0.6 s after scroll up at 227,400<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after scroll up at 227,400">

28. 👁 watched, 1.1 s after scroll up at 227,400<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after scroll up at 227,400">

29. 👁 watched, 1.6 s after scroll up at 227,400<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after scroll up at 227,400">

30. 👁 watched, 2.1 s after scroll up at 227,400<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after scroll up at 227,400">

31. 👁 watched, 2.6 s after scroll up at 227,400<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.6 s after scroll up at 227,400">

32. 👁 watched, 3.1 s after scroll up at 227,400<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.1 s after scroll up at 227,400">

33. 👁 watched, 3.6 s after scroll up at 227,400<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.6 s after scroll up at 227,400">

34. 👁 watched, scroll down at 227,400<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, scroll down at 227,400">

35. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after scroll down at 227,400">

36. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after scroll down at 227,400">

37. 👁 watched, 1.6 s after scroll down at 227,400<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after scroll down at 227,400">

38. 👁 watched, 2.1 s after scroll down at 227,400<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.1 s after scroll down at 227,400">

39. 👁 watched, 2.6 s after scroll down at 227,400<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.6 s after scroll down at 227,400">

40. 👁 watched, 3.1 s after scroll down at 227,400<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 3.1 s after scroll down at 227,400">

41. 👁 watched, 3.6 s after scroll down at 227,400<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 3.6 s after scroll down at 227,400">

42. 👁 watched, 4.1 s after scroll down at 227,400<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 4.1 s after scroll down at 227,400">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
