# WatchTime · moving a feed's time back ten minutes

✅ **Holds.** After −5m twice, Time read "Feed · −10m" over 9:04 AM with the clock at 9:14, spoken "Feed, 9:04 AM, 10 minutes earlier". Done brought back Logged reading "Food at 9:04 AM". Once Logged had closed, the Feed row read "11m", then "12m" at 9:16, spoken "Last feed, food, 12 minutes ago, at 9:04 AM": the clock minutes since the moved time. I did not see "10m", because the minute had turned by the time Logged closed. For some seconds the title clock still showed 9:14 beside "11m", then jumped straight to 9:16. I take that as the title clock lagging after I switched the test clock from stepped to real time, not as the row being wrong.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a feed's time back ten minutes
Given Time for a food feed logged just now
When the parent taps −5m twice and Done
Then Time read "Feed · −10m" over the time 10 minutes ago, spoken "Feed," that time ", 10 minutes earlier"
And Logged is back reading "Food at" the time 10 minutes ago
And once Logged has closed, the Feed row reads the clock minutes since the moved time ("10m" right then, "11m" once the minute turns)
```

**Test data**

- both devices reset with the phone's New: US, so no other logs remained
- a food feed logged on the watch at 9:14 AM, moved back to 9:04 AM
- the watch's test clock set to 0.85 s a step to hold Logged and Time open, then back to real time after Done

**Steps** (62)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 75,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 75,712">

3. after: click at 228,508<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 228,508">

4. 👁 watched, 0.6 s after wait 0.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after wait 0.5 s">

5. 👁 watched, 1.1 s after wait 0.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after wait 0.5 s">

6. 👁 watched, 1.6 s after wait 0.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after wait 0.5 s">

7. 👁 watched, 2.1 s after wait 0.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after wait 0.5 s">

8. 👁 watched, 2.6 s after wait 0.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after wait 0.5 s">

9. 👁 watched, click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 840,712">

10. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 840,712">

11. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 840,712">

12. 👁 watched, click at 494,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 494,712">

13. after: wait 0.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 0.5 s">

14. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 359,712">

15. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 6.1 s after click at 359,712">

16. 👁 watched, click at 912,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 912,712">

17. after: click at 359,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 359,712">

18. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 227,271">

19. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 227,271">

20. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 227,271">

21. after: click at 227,271<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,271">

22. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.5 s after click at 227,484">

23. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.9 s after click at 227,484">

24. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.3 s after click at 227,484">

25. after: click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,484">

26. after: click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 840,712">

27. after: click at 494,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 494,712">

28. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 3.6 s after click at 359,712">

29. 👁 watched, click at 912,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 912,712">

30. after: click at 359,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 359,712">

31. after: click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 840,712">

32. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 227,271">

33. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 227,271">

34. 👁 watched, click at 227,484<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 227,484">

35. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 227,484">

36. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 227,484">

37. 👁 watched, click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 950,712">

38. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 950,712">

39. 👁 watched, click at 227,382<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 227,382">

40. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 227,382">

41. 👁 watched, click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 950,712">

42. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 950,712">

43. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 950,712">

44. after: click at 227,271<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 227,271">

45. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after click at 155,324">

46. 👁 watched, click at 155,324<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 155,324">

47. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.6 s after click at 155,324">

48. 👁 watched, click at 227,508<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 227,508">

49. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 227,508">

50. 👁 watched, click at 840,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 840,712">

51. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.6 s after click at 840,712">

52. 👁 watched, click at 840,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 840,712">

53. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 840,712">

54. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 2.1 s after click at 840,712">

55. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 3.1 s after click at 840,712">

56. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 4.1 s after click at 840,712">

57. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 5.1 s after click at 840,712">

58. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 6.1 s after click at 840,712">

59. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 7.1 s after click at 840,712">

60. 👁 watched, wait 1 s<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, wait 1 s">

61. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 5.1 s after wait 1 s">

62. 👁 watched, 10.1 s after wait 1 s<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 10.1 s after wait 1 s">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="moving a feed's time back ten minutes: the final screen">
