# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Food at 3:29 PM" (10 minutes before the feed's 3:39 PM) and "Woke up too" was gone. Once Logged had closed, Main's title reads "Asleep 8m" at 3:41, matching the sleep's unchanged start at 3:33 PM, and the sleep edge button reads "Woke up". The sleep was 6 minutes old rather than 5 when the feed was logged, as the clock moved on during setup; the moved feed is still before the sleep began.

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

- typed “sleep 5m to now”
- a running sleep started at 3:33 PM, made on the phone with "sleep 5m to now" and synced to the watch
- a food feed logged on the watch at 3:39 PM during that sleep, then moved to 3:29 PM

**Steps** (72)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,480">

3. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,480">

4. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 227,480">

5. after: click at 227,480<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,480">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 228,191">

8. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 228,191">

9. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 228,191">

10. after: click at 228,191<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 228,191">

11. after: click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 155,324">

12. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 227,508">

13. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,508">

14. 👁 watched, click at 227,271<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 227,271">

15. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 227,271">

16. 👁 watched, click at 227,482<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 227,482">

17. 👁 watched, 0.6 s after click at 227,482<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 227,482">

18. 👁 watched, 1.1 s after click at 227,482<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 227,482">

19. 👁 watched, 1.6 s after click at 227,482<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 227,482">

20. after: click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,508">

21. after: click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 840,712">

22. after: click at 494,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 494,712">

23. after: type “sleep 5m to now” at 630,490<br>
   <img src="step-23.png" width="512" alt="step 23: after: type “sleep 5m to now” at 630,490">

24. 👁 watched, 3.1 s after click at 358,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 358,712">

25. 👁 watched, 6.1 s after click at 358,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 6.1 s after click at 358,712">

26. 👁 watched, click at 912,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 912,712">

27. after: click at 358,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 358,712">

28. after: click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 840,712">

29. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 227,271">

30. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 227,271">

31. 👁 watched, click at 227,482<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 227,482">

32. 👁 watched, 0.6 s after click at 227,482<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 227,482">

33. 👁 watched, click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 950,712">

34. after: click at 227,271<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 227,271">

35. after: click at 227,360<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 227,360">

36. after: click at 155,324<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 155,324">

37. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 227,508">

38. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 227,508">

39. 👁 watched, wait 1 s<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, wait 1 s">

40. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after wait 1 s">

41. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.1 s after wait 1 s">

42. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 3.1 s after wait 1 s">

43. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 4.1 s after wait 1 s">

44. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 5.1 s after wait 1 s">

45. 👁 watched, 6.1 s after wait 1 s<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 6.1 s after wait 1 s">

46. 👁 watched, 7.1 s after wait 1 s<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 7.1 s after wait 1 s">

47. 👁 watched, click at 950,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 950,712">

48. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 950,712">

49. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 2.1 s after click at 950,712">

50. 👁 watched, click at 840,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 840,712">

51. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 840,712">

52. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.1 s after click at 840,712">

53. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 3.1 s after click at 840,712">

54. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 4.1 s after click at 840,712">

55. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 5.1 s after click at 840,712">

56. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 6.1 s after click at 840,712">

57. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 7.1 s after click at 840,712">

58. 👁 watched, click at 840,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, click at 840,712">

59. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.1 s after click at 840,712">

60. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.1 s after click at 840,712">

61. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 3.1 s after click at 840,712">

62. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 4.1 s after click at 840,712">

63. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 5.1 s after click at 840,712">

64. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 6.1 s after click at 840,712">

65. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 7.1 s after click at 840,712">

66. 👁 watched, wait 5 s<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, wait 5 s">

67. 👁 watched, 4.1 s after wait 5 s<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 4.1 s after wait 5 s">

68. 👁 watched, click at 226,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, click at 226,712">

69. 👁 watched, 1.1 s after click at 226,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.1 s after click at 226,712">

70. 👁 watched, click at 226,517<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, click at 226,517">

71. 👁 watched, 1.1 s after click at 226,517<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 1.1 s after click at 226,517">

72. 👁 watched, 2.1 s after click at 226,517<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 2.1 s after click at 226,517">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
