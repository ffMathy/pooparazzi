# WatchTime · moving a feed's time back ten minutes

✅ **Holds.** For a food feed logged at 9:25 PM, tapping −5m twice made Time read "Feed · −10m" over 9:15 PM, spoken "Feed, 9:15 PM, 10 minutes earlier". After Done, Logged was back reading "Food at 9:15 PM". Once Logged had closed, the Feed row read "11m", then "12m" as the minute turned; it now shows "12m" with the watch clock at 9:27, which is the clock minutes since 9:15 PM. "10m" itself was not seen, because the minute had already turned when Logged closed. The clock at the top lagged at 9:25 on the watched screens before catching up to 9:27; the scenario doesn't cover that clock.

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

- a fresh install of the phone and watch, with no feeds logged
- one food feed logged on the watch at 9:25 PM, moved back to 9:15 PM

**Steps** (55)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 75,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 75,712">

3. after: click at 227,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,382">

4. after: wait 0.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.5 s">

5. after: click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 840,712">

6. after: click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,271">

7. after: click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,484">

8. after: click at 227,382<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,382">

9. after: click at 75,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 75,712">

10. after: click at 227,271<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,271">

11. after: click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 840,712">

12. after: wait 0.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.5 s">

13. after: click at 227,382<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,382">

14. after: click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 155,324">

15. after: click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 155,324">

16. after: click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,508">

17. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 840,712">

18. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 840,712">

19. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 840,712">

20. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.1 s after click at 840,712">

21. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 5.1 s after click at 840,712">

22. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 6.1 s after click at 840,712">

23. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 7.1 s after click at 840,712">

24. 👁 watched, click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 840,712">

25. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 840,712">

26. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 840,712">

27. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 3.1 s after click at 840,712">

28. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 4.1 s after click at 840,712">

29. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 5.1 s after click at 840,712">

30. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 6.1 s after click at 840,712">

31. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 7.1 s after click at 840,712">

32. 👁 watched, click at 494,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 494,712">

33. after: click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 840,712">

34. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.1 s after click at 359,712">

35. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 4.1 s after click at 359,712">

36. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 6.1 s after click at 359,712">

37. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 8.1 s after click at 359,712">

38. 👁 watched, click at 912,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 912,712">

39. after: click at 359,712<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 359,712">

40. after: click at 227,271<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 227,271">

41. after: click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 840,712">

42. after: wait 0.5 s<br>
   <img src="step-42.png" width="512" alt="step 42: after: wait 0.5 s">

43. after: click at 227,382<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 227,382">

44. after: click at 155,324<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 155,324">

45. after: wait 0.5 s<br>
   <img src="step-45.png" width="512" alt="step 45: after: wait 0.5 s">

46. after: wait 0.5 s<br>
   <img src="step-46.png" width="512" alt="step 46: after: wait 0.5 s">

47. after: click at 840,712<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 840,712">

48. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 840,712">

49. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 2.1 s after click at 840,712">

50. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 3.1 s after click at 840,712">

51. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 4.1 s after click at 840,712">

52. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 5.1 s after click at 840,712">

53. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 6.1 s after click at 840,712">

54. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 7.1 s after click at 840,712">

55. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="moving a feed's time back ten minutes: the final screen">
