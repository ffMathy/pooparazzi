# RepeatDiaper · the same diaper again within five seconds

✅ **Holds.** After the second pee save, the notice card read "Pee" over "Already logged at 3:11 PM". That is the time of the first pee, which the Pee row also shows as 3:11 PM. The notice was still up after about 1.7 s of phone time on the stepped clock. Once the clock was set to real time it went away about 2 s later (watched screen 4). Today came back in its place showing 1 feed, 1 pee, 0 poop, so the repeat did not count twice.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same diaper again within five seconds
Given a pee saved from the Diaper sheet a moment ago
When the parent saves a pee again, within five seconds of the first
Then the notice reads "Pee" over "Already logged at" the first change's time
And two seconds later the notice is gone, and Today is back in its place, still counting 1 pee
```

**Test data**

- a fresh US install with one feed (food) logged by mistake at 3:11 PM
- one pee saved from the Diaper sheet at 3:11 PM, then a second pee saved within five seconds

**Steps** (70)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 233,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 233,553">

3. after: click at 776,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 776,712">

4. after: click at 132,541<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 132,541">

5. 👁 watched, 0.7 s after click at 233,647<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.7 s after click at 233,647">

6. 👁 watched, 1.2 s after click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.2 s after click at 233,647">

7. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 233,647">

8. 👁 watched, click at 263,539<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 263,539">

9. after: click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 233,647">

10. after: click at 233,553<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 233,553">

11. after: click at 132,541<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 132,541">

12. after: click at 382,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 382,712">

13. after: click at 159,429<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,429">

14. after: click at 288,22<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 288,22">

15. after: click at 233,553<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 233,553">

16. after: click at 132,541<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 132,541">

17. after: click at 233,647<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 233,647">

18. after: click at 382,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 382,712">

19. after: click at 159,429<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 159,429">

20. after: click at 288,22<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 288,22">

21. after: click at 776,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 776,712">

22. after: click at 233,553<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 233,553">

23. after: click at 278,323<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 278,323">

24. after: click at 132,541<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 132,541">

25. after: click at 233,553<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 233,553">

26. after: click at 265,322<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 265,322">

27. after: click at 650,400<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 650,400">

28. after: click at 132,541<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 132,541">

29. after: click at 650,480<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 650,480">

30. after: click at 650,400<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 650,400">

31. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 233,647">

32. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 233,647">

33. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 233,647">

34. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.1 s after click at 233,647">

35. 👁 watched, 2.7 s after click at 233,647<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.7 s after click at 233,647">

36. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.1 s after click at 233,647">

37. 👁 watched, 3.7 s after click at 233,647<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 3.7 s after click at 233,647">

38. 👁 watched, click at 650,400<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 650,400">

39. 👁 watched, 0.7 s after click at 650,400<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.7 s after click at 650,400">

40. 👁 watched, 1.2 s after click at 650,400<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.2 s after click at 650,400">

41. 👁 watched, 1.7 s after click at 650,400<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.7 s after click at 650,400">

42. 👁 watched, click at 650,400<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 650,400">

43. 👁 watched, 0.7 s after click at 650,400<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.7 s after click at 650,400">

44. 👁 watched, 1.2 s after click at 650,400<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.2 s after click at 650,400">

45. 👁 watched, 1.7 s after click at 650,400<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.7 s after click at 650,400">

46. 👁 watched, 2.2 s after click at 650,400<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 2.2 s after click at 650,400">

47. 👁 watched, 2.6 s after click at 650,400<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 2.6 s after click at 650,400">

48. 👁 watched, click at 650,400<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 650,400">

49. 👁 watched, 0.6 s after click at 650,400<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 650,400">

50. 👁 watched, 1.1 s after click at 650,400<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 650,400">

51. 👁 watched, 1.6 s after click at 650,400<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.6 s after click at 650,400">

52. 👁 watched, 2.2 s after click at 650,400<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.2 s after click at 650,400">

53. 👁 watched, 2.6 s after click at 650,400<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 2.6 s after click at 650,400">

54. 👁 watched, click at 776,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 776,712">

55. 👁 watched, 0.6 s after click at 776,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after click at 776,712">

56. 👁 watched, 1.1 s after click at 776,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 776,712">

57. 👁 watched, 1.6 s after click at 776,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.6 s after click at 776,712">

58. 👁 watched, 2.1 s after click at 776,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 2.1 s after click at 776,712">

59. 👁 watched, 2.6 s after click at 776,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 2.6 s after click at 776,712">

60. 👁 watched, 3.1 s after click at 776,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 3.1 s after click at 776,712">

61. 👁 watched, 3.6 s after click at 776,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 3.6 s after click at 776,712">

62. 👁 watched, click at 776,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, click at 776,712">

63. 👁 watched, 0.6 s after click at 776,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 0.6 s after click at 776,712">

64. 👁 watched, 1.1 s after click at 776,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 1.1 s after click at 776,712">

65. 👁 watched, 1.6 s after click at 776,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.6 s after click at 776,712">

66. 👁 watched, 2.1 s after click at 776,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 2.1 s after click at 776,712">

67. 👁 watched, 2.6 s after click at 776,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 2.6 s after click at 776,712">

68. 👁 watched, 3.1 s after click at 776,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 3.1 s after click at 776,712">

69. 👁 watched, 3.6 s after click at 776,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 3.6 s after click at 776,712">

70. 👁 watched, 4.1 s after click at 776,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 4.1 s after click at 776,712">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
