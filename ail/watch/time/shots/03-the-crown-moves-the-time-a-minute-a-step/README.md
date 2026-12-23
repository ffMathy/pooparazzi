# WatchTime · the crown moves the time a minute a step

✅ **Holds.** Time was open on a food feed logged at 9:04 PM. After three crown steps anticlockwise it read "Feed · −3m" over 9:01 PM, and after one step clockwise it reads "Feed · −2m" over 9:02 PM, 2 minutes before the feed's logged time (spoken "Feed, 9:02 PM, 2 minutes earlier"). The watch clock has moved on to 9:06 during the test, but the offset counts from the time Time opened with.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged on the watch at 9:04 PM, its time opened from Logged and not saved with Done

**Steps** (64)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,484">

5. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.5 s after click at 227,484">

6. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.9 s after click at 227,484">

7. 👁 watched, click at 227,382<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 227,382">

8. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 227,382">

9. 👁 watched, 1.1 s after click at 227,382<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,382">

10. 👁 watched, click at 227,382<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 227,382">

11. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 227,382">

12. 👁 watched, 1.1 s after click at 227,382<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,382">

13. 👁 watched, scroll up at 227,400<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, scroll up at 227,400">

14. 👁 watched, 0.6 s after scroll up at 227,400<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after scroll up at 227,400">

15. 👁 watched, 1.1 s after scroll up at 227,400<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after scroll up at 227,400">

16. 👁 watched, scroll down at 227,400<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, scroll down at 227,400">

17. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after scroll down at 227,400">

18. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after scroll down at 227,400">

19. 👁 watched, 1.6 s after scroll down at 227,400<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after scroll down at 227,400">

20. after: click at 227,271<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,271">

21. 👁 watched, 0.6 s after wait 0.5 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after wait 0.5 s">

22. 👁 watched, 1.1 s after wait 0.5 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after wait 0.5 s">

23. 👁 watched, 1.6 s after wait 0.5 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after wait 0.5 s">

24. 👁 watched, scroll down at 227,400<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, scroll down at 227,400">

25. 👁 watched, 0.5 s after scroll down at 227,400<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.5 s after scroll down at 227,400">

26. 👁 watched, 0.9 s after scroll down at 227,400<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.9 s after scroll down at 227,400">

27. 👁 watched, 1.3 s after scroll down at 227,400<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.3 s after scroll down at 227,400">

28. 👁 watched, 1.7 s after scroll down at 227,400<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.7 s after scroll down at 227,400">

29. 👁 watched, 2.1 s after scroll down at 227,400<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after scroll down at 227,400">

30. 👁 watched, 2.5 s after scroll down at 227,400<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.5 s after scroll down at 227,400">

31. 👁 watched, 2.9 s after scroll down at 227,400<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.9 s after scroll down at 227,400">

32. 👁 watched, 3.3 s after scroll down at 227,400<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.3 s after scroll down at 227,400">

33. 👁 watched, 3.7 s after scroll down at 227,400<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.7 s after scroll down at 227,400">

34. 👁 watched, scroll down at 227,330<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, scroll down at 227,330">

35. 👁 watched, 0.3 s after scroll down at 227,330<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.3 s after scroll down at 227,330">

36. 👁 watched, 0.5 s after scroll down at 227,330<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.5 s after scroll down at 227,330">

37. 👁 watched, 0.7 s after scroll down at 227,330<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.7 s after scroll down at 227,330">

38. 👁 watched, 0.9 s after scroll down at 227,330<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.9 s after scroll down at 227,330">

39. 👁 watched, 1.1 s after scroll down at 227,330<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after scroll down at 227,330">

40. 👁 watched, 1.3 s after scroll down at 227,330<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.3 s after scroll down at 227,330">

41. 👁 watched, 1.5 s after scroll down at 227,330<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.5 s after scroll down at 227,330">

42. 👁 watched, 1.7 s after scroll down at 227,330<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.7 s after scroll down at 227,330">

43. 👁 watched, 1.9 s after scroll down at 227,330<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.9 s after scroll down at 227,330">

44. 👁 watched, scroll up at 227,330<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, scroll up at 227,330">

45. 👁 watched, 0.4 s after scroll up at 227,330<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.4 s after scroll up at 227,330">

46. 👁 watched, 0.7 s after scroll up at 227,330<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.7 s after scroll up at 227,330">

47. 👁 watched, 1 s after scroll up at 227,330<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1 s after scroll up at 227,330">

48. 👁 watched, 1.3 s after scroll up at 227,330<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.3 s after scroll up at 227,330">

49. 👁 watched, 1.6 s after scroll up at 227,330<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.6 s after scroll up at 227,330">

50. 👁 watched, 1.9 s after scroll up at 227,330<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.9 s after scroll up at 227,330">

51. 👁 watched, 2.2 s after scroll up at 227,330<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 2.2 s after scroll up at 227,330">

52. 👁 watched, 2.5 s after scroll up at 227,330<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.5 s after scroll up at 227,330">

53. 👁 watched, 2.8 s after scroll up at 227,330<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 2.8 s after scroll up at 227,330">

54. 👁 watched, scroll down at 227,330<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, scroll down at 227,330">

55. 👁 watched, 0.5 s after scroll down at 227,330<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.5 s after scroll down at 227,330">

56. 👁 watched, 0.9 s after scroll down at 227,330<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.9 s after scroll down at 227,330">

57. 👁 watched, 1.3 s after scroll down at 227,330<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.3 s after scroll down at 227,330">

58. 👁 watched, 1.7 s after scroll down at 227,330<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.7 s after scroll down at 227,330">

59. 👁 watched, 2.1 s after scroll down at 227,330<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 2.1 s after scroll down at 227,330">

60. 👁 watched, 2.5 s after scroll down at 227,330<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.5 s after scroll down at 227,330">

61. 👁 watched, 2.9 s after scroll down at 227,330<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 2.9 s after scroll down at 227,330">

62. 👁 watched, 3.3 s after scroll down at 227,330<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 3.3 s after scroll down at 227,330">

63. 👁 watched, 3.7 s after scroll down at 227,330<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 3.7 s after scroll down at 227,330">

64. 👁 watched, 4.1 s after scroll down at 227,330<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 4.1 s after scroll down at 227,330">

**The screen it ended on**, after: wait 0.5 s

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
