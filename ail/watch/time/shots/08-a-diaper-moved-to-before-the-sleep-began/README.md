# WatchTime · a diaper moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Diaper at 10:20 PM" (10 minutes before the logged 10:30 PM) and "Woke up too" was gone. Once Logged closed, Main's title reads "Asleep 6m" at 10:31 for the sleep since 10:25 PM (the clock minute turned from 10:30 during the steps, so 6m is how long since its start), and the sleep edge button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper moved to before the sleep began leaves it running
Given a sleep that started 5 minutes ago, and Logged for a plain diaper change logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done
Then Logged reads "Diaper at" the time 10 minutes ago, and "Woke up too" is gone
And once Logged has closed, Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), and the sleep edge button "Woke up"
```

**Test data**

- a sleep started at 10:25 PM, 5 minutes before the diaper change was logged
- a plain diaper change logged at 10:30 PM during that sleep, moved to 10:20 PM

**Steps** (49)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,376">

3. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,376">

4. 👁 watched, click at 227,498<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,498">

5. 👁 watched, 0.6 s after click at 227,498<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,498">

6. 👁 watched, 1.1 s after click at 227,498<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,498">

7. 👁 watched, click at 248,360<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 248,360">

8. 👁 watched, 0.6 s after click at 248,360<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 248,360">

9. 👁 watched, 1.1 s after click at 248,360<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 248,360">

10. 👁 watched, click at 248,360<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 248,360">

11. 👁 watched, 0.6 s after click at 248,360<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 248,360">

12. 👁 watched, 1.1 s after click at 248,360<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 248,360">

13. 👁 watched, click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 155,324">

14. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 155,324">

15. 👁 watched, click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 155,324">

16. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 155,324">

17. 👁 watched, click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 227,508">

18. 👁 watched, 0.7 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.7 s after click at 227,508">

19. 👁 watched, 1.3 s after click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.3 s after click at 227,508">

20. 👁 watched, 1.9 s after click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.9 s after click at 227,508">

21. 👁 watched, 2.5 s after click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.5 s after click at 227,508">

22. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.1 s after click at 227,508">

23. 👁 watched, 3.7 s after click at 227,508<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.7 s after click at 227,508">

24. 👁 watched, 4.3 s after click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 4.3 s after click at 227,508">

25. 👁 watched, 4.9 s after click at 227,508<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 4.9 s after click at 227,508">

26. 👁 watched, 5.5 s after click at 227,508<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 5.5 s after click at 227,508">

27. 👁 watched, 6.1 s after click at 227,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 6.1 s after click at 227,508">

28. 👁 watched, 6.7 s after click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 6.7 s after click at 227,508">

29. 👁 watched, 7.3 s after click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 7.3 s after click at 227,508">

30. 👁 watched, 7.9 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 7.9 s after click at 227,508">

31. 👁 watched, 8.5 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 8.5 s after click at 227,508">

32. 👁 watched, click at 825,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 825,712">

33. 👁 watched, 0.7 s after click at 825,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.7 s after click at 825,712">

34. 👁 watched, click at 825,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 825,712">

35. 👁 watched, 0.7 s after click at 825,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.7 s after click at 825,712">

36. 👁 watched, 1.3 s after click at 825,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.3 s after click at 825,712">

37. after: click at 227,376<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 227,376">

38. 👁 watched, 0.7 s after click at 825,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.7 s after click at 825,712">

39. 👁 watched, 1.3 s after click at 825,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.3 s after click at 825,712">

40. after: click at 825,712<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 825,712">

41. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 825,712">

42. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 825,712">

43. 👁 watched, click at 825,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 825,712">

44. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 825,712">

45. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 825,712">

46. 👁 watched, click at 825,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 825,712">

47. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.6 s after click at 825,712">

48. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 825,712">

49. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.6 s after click at 825,712">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="a diaper moved to before the sleep began leaves it running: the final screen">
