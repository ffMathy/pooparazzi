# WatchTime · moving a feed's time back ten minutes

✅ **Holds.** After −5m twice, Time read "Feed · −10m" over 3:58 AM (from 4:08 AM), spoken "Feed, 3:58 AM, 10 minutes earlier". Done brought Logged back reading "Food at 3:58 AM". Once Logged had closed, the Feed row read the clock minutes since 3:58: 12m at 4:10, and 13m at 4:11 on the screen now ("Last feed, food, 13 minutes ago, at 3:58 AM"). Not seen: "10m" right at the close. The test clock had been held during the steps, so the row already read 11m when Main appeared, while the title clock still showed 4:08 until it caught up at real time.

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

- a food feed logged on the watch at 4:08 AM, moved back 10 minutes to 3:58 AM
- the watch reset with New watch before the feed was logged, so no diapers or sleep

**Steps** (53)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.5 s after click at 227,484">

5. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 227,484">

6. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 227,484">

7. after: click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,484">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. after: click at 572,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 572,712">

10. after: click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 840,712">

11. after: wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1 s">

12. after: wait 0.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.5 s">

13. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 227,382">

14. 👁 watched, click at 227,382<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 227,382">

15. 👁 watched, 0.7 s after click at 227,382<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.7 s after click at 227,382">

16. 👁 watched, click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 155,324">

17. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.7 s after click at 155,324">

18. 👁 watched, click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 155,324">

19. 👁 watched, 0.8 s after click at 155,324<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.8 s after click at 155,324">

20. 👁 watched, 1.5 s after click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.5 s after click at 155,324">

21. after: click at 227,382<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,382">

22. 👁 watched, 0.9 s after click at 227,508<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.9 s after click at 227,508">

23. 👁 watched, wait 3 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, wait 3 s">

24. 👁 watched, 1.1 s after wait 3 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after wait 3 s">

25. 👁 watched, 2.1 s after wait 3 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after wait 3 s">

26. 👁 watched, 3.1 s after wait 3 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after wait 3 s">

27. 👁 watched, 4.1 s after wait 3 s<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 4.1 s after wait 3 s">

28. 👁 watched, 5.1 s after wait 3 s<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 5.1 s after wait 3 s">

29. 👁 watched, click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 840,712">

30. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 840,712">

31. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after click at 840,712">

32. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.1 s after click at 840,712">

33. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 4.1 s after click at 840,712">

34. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 5.1 s after click at 840,712">

35. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 6.1 s after click at 840,712">

36. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 7.1 s after click at 840,712">

37. 👁 watched, click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 840,712">

38. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 840,712">

39. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after click at 840,712">

40. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 3.1 s after click at 840,712">

41. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 4.1 s after click at 840,712">

42. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 5.1 s after click at 840,712">

43. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 6.1 s after click at 840,712">

44. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 7.1 s after click at 840,712">

45. 👁 watched, wait 1 s<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, wait 1 s">

46. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 5.1 s after wait 1 s">

47. 👁 watched, wait 1 s<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, wait 1 s">

48. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 5.1 s after wait 1 s">

49. 👁 watched, wait 1 s<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, wait 1 s">

50. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 5.1 s after wait 1 s">

51. 👁 watched, wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several">

52. 👁 watched, 5.1 s after wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 5.1 s after wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several">

53. 👁 watched, 10.1 s after wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 10.1 s after wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="moving a feed's time back ten minutes: the final screen">
