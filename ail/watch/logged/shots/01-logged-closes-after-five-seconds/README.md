# WatchLogged · logged closes after five seconds

✅ **Holds.** With the clock in real time and nothing touched after logging, Logged still read "Food at 11:14 AM" on the screens 4.1 s, 4.6 s and 5.1 s after the tap, its arc nearly drained. By 5.6 s Main was back, with the Feed row reading "just now" (spoken "Last feed, food, just now, at 11:14 AM") while the watch showed 11:14.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logged closes after five seconds
Given a food feed logged on the watch just now
When the parent does nothing
Then Logged still reads "Food at" its time four seconds later
And after five seconds Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a food feed logged on the watch at 11:11 AM, while the simulator clock was stepping (not used for the timing)
- a food feed logged on the watch at 11:14 AM with the clock in real time, the one judged

**Steps** (67)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,484">

4. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,484">

5. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,484">

6. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 227,484">

7. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.6 s after click at 227,484">

8. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 227,484">

9. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.6 s after click at 227,484">

10. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.1 s after click at 227,484">

11. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.6 s after click at 227,484">

12. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 5.1 s after click at 227,484">

13. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 5.6 s after click at 227,484">

14. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 6.1 s after click at 227,484">

15. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 6.6 s after click at 227,484">

16. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 7.1 s after click at 227,484">

17. 👁 watched, 7.6 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 7.6 s after click at 227,484">

18. 👁 watched, click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 840,712">

19. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 840,712">

20. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 840,712">

21. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 840,712">

22. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 840,712">

23. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after click at 840,712">

24. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 840,712">

25. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.6 s after click at 840,712">

26. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 4.1 s after click at 840,712">

27. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 4.6 s after click at 840,712">

28. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 5.1 s after click at 840,712">

29. 👁 watched, 5.6 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 5.6 s after click at 840,712">

30. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 6.1 s after click at 840,712">

31. 👁 watched, 6.6 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 6.6 s after click at 840,712">

32. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 7.1 s after click at 840,712">

33. 👁 watched, 7.6 s after click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 7.6 s after click at 840,712">

34. 👁 watched, click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 840,712">

35. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 840,712">

36. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 840,712">

37. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after click at 840,712">

38. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.1 s after click at 840,712">

39. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.6 s after click at 840,712">

40. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 3.1 s after click at 840,712">

41. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 3.6 s after click at 840,712">

42. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 4.1 s after click at 840,712">

43. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 4.6 s after click at 840,712">

44. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 5.1 s after click at 840,712">

45. 👁 watched, 5.6 s after click at 840,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 5.6 s after click at 840,712">

46. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 6.1 s after click at 840,712">

47. 👁 watched, 6.6 s after click at 840,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 6.6 s after click at 840,712">

48. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 7.1 s after click at 840,712">

49. 👁 watched, 7.6 s after click at 840,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 7.6 s after click at 840,712">

50. 👁 watched, click at 227,271<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 227,271">

51. after: click at 227,484<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 227,484">

52. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.6 s after click at 227,484">

53. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 227,484">

54. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.6 s after click at 227,484">

55. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 2.1 s after click at 227,484">

56. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 2.6 s after click at 227,484">

57. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 3.1 s after click at 227,484">

58. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 3.6 s after click at 227,484">

59. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 4.1 s after click at 227,484">

60. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 4.6 s after click at 227,484">

61. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 5.1 s after click at 227,484">

62. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 5.6 s after click at 227,484">

63. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 6.1 s after click at 227,484">

64. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 6.6 s after click at 227,484">

65. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 7.1 s after click at 227,484">

66. 👁 watched, 7.6 s after click at 227,484<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 7.6 s after click at 227,484">

67. 👁 watched, 8.1 s after click at 227,484<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 8.1 s after click at 227,484">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="logged closes after five seconds: the final screen">
