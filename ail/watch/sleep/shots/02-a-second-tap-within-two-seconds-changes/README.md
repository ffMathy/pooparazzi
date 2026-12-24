# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping Woke up just after the sleep started and its Logged was closed by a background tap turned the edge button into "Already" over "asleep", spoken "Already asleep", while the title stayed "Asleep &lt;1m". After about two seconds of app clock, stepped 0.3 s at a time, the button reads "Woke up" again, and the screen reader still says "Asleep since 12:32 AM", so the sleep kept running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing on the watch
Given a sleep started a second ago, its Logged closed with a tap on the background
When the parent taps Woke up
Then the sleep edge button reads "Already" over "asleep", spoken "Already asleep", and the sleep keeps running
And two seconds later it reads "Woke up" again
```

**Test data**

- a sleep started on the watch at 12:32 AM, its Logged closed with a tap on the background
- earlier sleeps from setup attempts, undone or cancelled before this one

**Steps** (62)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. 👁 watched, 0.6 s after click at 390,270<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 390,270">

6. 👁 watched, 1.1 s after click at 390,270<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 390,270">

7. 👁 watched, 1.6 s after click at 390,270<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 390,270">

8. 👁 watched, click at 50,450<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 50,450">

9. after: click at 390,270<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 390,270">

10. 👁 watched, 0.5 s after click at 227,490<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.5 s after click at 227,490">

11. 👁 watched, 0.9 s after click at 227,490<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.9 s after click at 227,490">

12. 👁 watched, 1.3 s after click at 227,490<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.3 s after click at 227,490">

13. 👁 watched, 1.7 s after click at 227,490<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.7 s after click at 227,490">

14. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 227,490">

15. 👁 watched, 2.5 s after click at 227,490<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.5 s after click at 227,490">

16. 👁 watched, 2.9 s after click at 227,490<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.9 s after click at 227,490">

17. 👁 watched, 3.3 s after click at 227,490<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.3 s after click at 227,490">

18. 👁 watched, 3.7 s after click at 227,490<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.7 s after click at 227,490">

19. 👁 watched, click at 390,270<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 390,270">

20. 👁 watched, 0.6 s after click at 390,270<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 390,270">

21. 👁 watched, 1.1 s after click at 390,270<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 390,270">

22. 👁 watched, 1.6 s after click at 390,270<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after click at 390,270">

23. 👁 watched, click at 50,450<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 50,450">

24. after: click at 227,490<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,490">

25. after: wait 0.1 s<br>
   <img src="step-25.png" width="512" alt="step 25: after: wait 0.1 s">

26. 👁 watched, 0.4 s after click at 390,270<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.4 s after click at 390,270">

27. 👁 watched, 0.7 s after click at 390,270<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.7 s after click at 390,270">

28. 👁 watched, 1 s after click at 390,270<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1 s after click at 390,270">

29. 👁 watched, click at 390,270<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 390,270">

30. after: click at 390,270<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 390,270">

31. after: wait 0.1 s<br>
   <img src="step-31.png" width="512" alt="step 31: after: wait 0.1 s">

32. after: click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 840,712">

33. after: click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 227,508">

34. 👁 watched, 0.5 s after click at 390,270<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.5 s after click at 390,270">

35. 👁 watched, 0.9 s after click at 390,270<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.9 s after click at 390,270">

36. 👁 watched, click at 385,205<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 385,205">

37. after: click at 390,270<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 390,270">

38. 👁 watched, 0.4 s after wait 0.1 s<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.4 s after wait 0.1 s">

39. 👁 watched, 0.7 s after wait 0.1 s<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.7 s after wait 0.1 s">

40. 👁 watched, 1 s after wait 0.1 s<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1 s after wait 0.1 s">

41. 👁 watched, 1.3 s after wait 0.1 s<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.3 s after wait 0.1 s">

42. 👁 watched, click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 950,712">

43. after: wait 0.1 s<br>
   <img src="step-43.png" width="512" alt="step 43: after: wait 0.1 s">

44. after: click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 950,712">

45. after: click at 390,270<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 390,270">

46. 👁 watched, 0.5 s after click at 227,480<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.5 s after click at 227,480">

47. 👁 watched, 0.9 s after click at 227,480<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.9 s after click at 227,480">

48. 👁 watched, 1.3 s after click at 227,480<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.3 s after click at 227,480">

49. after: click at 227,480<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 227,480">

50. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.5 s after click at 950,712">

51. 👁 watched, 0.9 s after click at 950,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.9 s after click at 950,712">

52. 👁 watched, click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 950,712">

53. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.5 s after click at 950,712">

54. 👁 watched, click at 950,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 950,712">

55. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.5 s after click at 950,712">

56. 👁 watched, click at 950,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, click at 950,712">

57. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.5 s after click at 950,712">

58. 👁 watched, click at 950,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, click at 950,712">

59. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 0.5 s after click at 950,712">

60. 👁 watched, click at 950,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 950,712">

61. 👁 watched, 0.5 s after click at 950,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.5 s after click at 950,712">

62. 👁 watched, 0.9 s after click at 950,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.9 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
