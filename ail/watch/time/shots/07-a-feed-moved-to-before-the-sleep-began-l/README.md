# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** After -5m twice and Done, Logged read "Food at 6:00 AM" (10 minutes before the 6:10 clock) with no "Woke up too". Once Logged closed, Main's title reads "Asleep 5m" (asleep since 6:05 AM) and the sleep edge button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed moved to before the sleep began leaves it running
Given a sleep that started 5 minutes ago, and Logged for a food feed logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done
Then Logged reads "Food at" the time 10 minutes ago, and "Woke up too" is gone
And once Logged has closed, Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 6:10 AM, its start moved to 6:05 AM (5 minutes ago)
- a food feed logged on the watch at 6:10 AM during that sleep, moved to 6:00 AM

**Steps** (57)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,490<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,490">

3. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,490">

4. 👁 watched, 1.6 s after click at 227,490<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 227,490">

5. 👁 watched, click at 248,382<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 248,382">

6. 👁 watched, 0.6 s after click at 248,382<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 248,382">

7. 👁 watched, 1.1 s after click at 248,382<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 248,382">

8. 👁 watched, 1.6 s after click at 248,382<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 248,382">

9. 👁 watched, click at 248,382<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 248,382">

10. 👁 watched, 0.6 s after click at 248,382<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 248,382">

11. 👁 watched, 1.1 s after click at 248,382<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 248,382">

12. 👁 watched, click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 155,324">

13. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 155,324">

14. 👁 watched, click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 227,508">

15. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,508">

16. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 227,508">

17. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 227,508">

18. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.1 s after click at 227,508">

19. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 5.1 s after click at 227,508">

20. 👁 watched, 6.1 s after click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 6.1 s after click at 227,508">

21. 👁 watched, click at 952,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 952,712">

22. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 952,712">

23. 👁 watched, click at 227,250<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 227,250">

24. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 227,250">

25. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 227,250">

26. 👁 watched, 1.6 s after click at 227,250<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 227,250">

27. 👁 watched, click at 227,270<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 227,270">

28. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 227,270">

29. 👁 watched, 1.1 s after click at 227,270<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 227,270">

30. 👁 watched, click at 227,484<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 227,484">

31. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 227,484">

32. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 227,484">

33. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 227,484">

34. 👁 watched, click at 248,382<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 248,382">

35. 👁 watched, 0.6 s after click at 248,382<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 248,382">

36. 👁 watched, 1.1 s after click at 248,382<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 248,382">

37. 👁 watched, click at 248,382<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 248,382">

38. 👁 watched, 0.6 s after click at 248,382<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 248,382">

39. 👁 watched, 1.1 s after click at 248,382<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 248,382">

40. 👁 watched, click at 155,324<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 155,324">

41. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 155,324">

42. 👁 watched, click at 155,324<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 155,324">

43. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 155,324">

44. 👁 watched, click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 227,508">

45. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after click at 227,508">

46. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after click at 227,508">

47. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.6 s after click at 227,508">

48. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 2.1 s after click at 227,508">

49. 👁 watched, click at 227,250<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 227,250">

50. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 227,250">

51. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 227,250">

52. 👁 watched, 1.6 s after click at 227,250<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.6 s after click at 227,250">

53. 👁 watched, click at 227,250<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 227,250">

54. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.6 s after click at 227,250">

55. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.1 s after click at 227,250">

56. 👁 watched, 1.6 s after click at 227,250<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.6 s after click at 227,250">

57. 👁 watched, 2.1 s after click at 227,250<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 2.1 s after click at 227,250">

**The screen it ended on**, after: click at 227,490

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
