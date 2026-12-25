# WatchTime · a diaper moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Diaper at 9:23 PM" (10 minutes before the 9:33 PM log) and "Woke up too" was gone. Once Logged had closed, Main's title reads "Asleep 13m" at 9:41, which is the time since the unchanged 9:28 PM start (the clock had jumped on from 9:33 when I switched the test clock to real time, so it is not "5m"). The sleep edge button reads "Woke up", and the Diaper row reads 18m, matching 9:23 PM.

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

- a sleep running since 9:28 PM, 5 minutes before the diaper was logged
- a plain diaper change logged at 9:33 PM, moved back to 9:23 PM

**Steps** (54)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.3 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.3 s">

3. after: wait 0.3 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 0.3 s">

4. after: click at 227,360<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,360">

5. after: click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 155,324">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

7. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,508">

8. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,508">

9. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 227,508">

10. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 227,508">

11. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 227,508">

12. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 227,508">

13. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.6 s after click at 227,508">

14. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 4.1 s after click at 227,508">

15. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.6 s after click at 227,508">

16. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 5.1 s after click at 227,508">

17. 👁 watched, 5.6 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 5.6 s after click at 227,508">

18. 👁 watched, 6.1 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 6.1 s after click at 227,508">

19. 👁 watched, 6.6 s after click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 6.6 s after click at 227,508">

20. 👁 watched, 7.1 s after click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 7.1 s after click at 227,508">

21. 👁 watched, 7.6 s after click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 7.6 s after click at 227,508">

22. 👁 watched, click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 840,712">

23. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 840,712">

24. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 840,712">

25. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 840,712">

26. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 840,712">

27. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.6 s after click at 840,712">

28. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 3.1 s after click at 840,712">

29. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 3.6 s after click at 840,712">

30. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 4.1 s after click at 840,712">

31. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 4.6 s after click at 840,712">

32. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 5.1 s after click at 840,712">

33. 👁 watched, 5.6 s after click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 5.6 s after click at 840,712">

34. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 6.1 s after click at 840,712">

35. 👁 watched, 6.6 s after click at 840,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 6.6 s after click at 840,712">

36. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 7.1 s after click at 840,712">

37. 👁 watched, 7.6 s after click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 7.6 s after click at 840,712">

38. 👁 watched, click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 840,712">

39. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 840,712">

40. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 840,712">

41. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.6 s after click at 840,712">

42. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.1 s after click at 840,712">

43. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.6 s after click at 840,712">

44. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 3.1 s after click at 840,712">

45. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 3.6 s after click at 840,712">

46. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 4.1 s after click at 840,712">

47. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 4.6 s after click at 840,712">

48. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 5.1 s after click at 840,712">

49. 👁 watched, 5.6 s after click at 840,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 5.6 s after click at 840,712">

50. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 6.1 s after click at 840,712">

51. 👁 watched, 6.6 s after click at 840,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 6.6 s after click at 840,712">

52. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 7.1 s after click at 840,712">

53. 👁 watched, 7.6 s after click at 840,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 7.6 s after click at 840,712">

54. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a diaper moved to before the sleep began leaves it running: the final screen">
