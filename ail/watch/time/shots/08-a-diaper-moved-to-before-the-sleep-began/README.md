# WatchTime · a diaper moved to before the sleep began leaves it running

✅ **Holds.** With a sleep since 12:35 PM and a plain diaper logged at 12:40 PM (Logged read "Woke up too"), tapping its time, −5m twice and Done brought back Logged reading "Diaper at 12:30 PM", 10 minutes earlier, with "Woke up too" gone. Once Logged closed, Main at 12:40 shows the title "Asleep 5m" (since 12:35 PM) and the sleep edge button "Woke up".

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

- a sleep started on the watch at 12:35 PM, 5 minutes old and still running
- a plain diaper change logged at 12:40 PM during that sleep, moved to 12:30 PM
- from an earlier setup attempt: a sleep from 12:30 PM ended by a plain diaper change at 12:35 PM

**Steps** (66)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 245,191<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 245,191">

3. after: scroll down at 227,400<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 227,400">

4. after: click at 227,508<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,508">

5. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,376">

6. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,376">

7. 👁 watched, click at 227,495<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 227,495">

8. 👁 watched, 0.7 s after click at 227,495<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.7 s after click at 227,495">

9. 👁 watched, 1.3 s after click at 227,495<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.3 s after click at 227,495">

10. after: click at 227,376<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,376">

11. 👁 watched, 0.6 s after click at 248,360<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 248,360">

12. 👁 watched, 1.1 s after click at 248,360<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 248,360">

13. after: click at 248,360<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 248,360">

14. after: click at 841,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 841,712">

15. after: wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 1 s">

16. after: wait 1 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 1 s">

17. after: wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 1 s">

18. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 950,712">

19. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 950,712">

20. 👁 watched, click at 841,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 841,712">

21. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 841,712">

22. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 841,712">

23. 👁 watched, click at 841,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 841,712">

24. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 841,712">

25. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 841,712">

26. 👁 watched, wait 15 s, not the 120 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, wait 15 s, not the 120 s asked for: a wait is at most 15 s, so a longer one takes several">

27. after: click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 950,712">

28. after: wait 15 s<br>
   <img src="step-28.png" width="512" alt="step 28: after: wait 15 s">

29. after: wait 15 s<br>
   <img src="step-29.png" width="512" alt="step 29: after: wait 15 s">

30. after: wait 15 s<br>
   <img src="step-30.png" width="512" alt="step 30: after: wait 15 s">

31. after: click at 841,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 841,712">

32. after: click at 227,376<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 227,376">

33. 👁 watched, 0.6 s after click at 227,495<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 227,495">

34. 👁 watched, 1.1 s after click at 227,495<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,495">

35. 👁 watched, click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 950,712">

36. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 950,712">

37. 👁 watched, click at 248,360<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 248,360">

38. 👁 watched, 0.6 s after click at 248,360<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 248,360">

39. 👁 watched, click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 950,712">

40. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 950,712">

41. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 950,712">

42. after: click at 227,495<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 227,495">

43. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 155,324">

44. 👁 watched, click at 155,324<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 155,324">

45. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after click at 155,324">

46. 👁 watched, click at 227,508<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 227,508">

47. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.6 s after click at 227,508">

48. 👁 watched, click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 950,712">

49. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 950,712">

50. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 950,712">

51. 👁 watched, click at 950,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 950,712">

52. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.6 s after click at 950,712">

53. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 950,712">

54. 👁 watched, click at 950,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 950,712">

55. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after click at 950,712">

56. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 950,712">

57. 👁 watched, click at 950,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, click at 950,712">

58. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.6 s after click at 950,712">

59. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.1 s after click at 950,712">

60. 👁 watched, click at 950,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 950,712">

61. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.6 s after click at 950,712">

62. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 1.1 s after click at 950,712">

63. 👁 watched, click at 950,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, click at 950,712">

64. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.6 s after click at 950,712">

65. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.1 s after click at 950,712">

66. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.6 s after click at 950,712">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="a diaper moved to before the sleep began leaves it running: the final screen">
