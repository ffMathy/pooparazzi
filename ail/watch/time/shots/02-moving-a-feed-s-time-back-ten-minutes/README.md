# WatchTime · moving a feed's time back ten minutes

✅ **Holds.** After tapping −5m twice, Time read "Feed · −10m" over 12:08 PM (logged at 12:18 PM), spoken "Feed, 12:08 PM, 10 minutes earlier". Done brought Logged back reading "Food at 12:08 PM". Once Logged closed, Main's Feed row read "10m" at 12:18. With the clock running again it now reads "12m" at 12:20, spoken "Last feed, food, 12 minutes ago, at 12:08 PM", so it counts the clock minutes since the moved time. The clock jumped past 12:19, so "11m" itself was not seen.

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

- a food feed logged on the watch at 12:18 PM, moved back to 12:08 PM
- the watch reset with New watch before logging, so no other feeds or diapers
- the test bench's clock stepped at 0.85 s a step while performing, then set back to real time

**Steps** (53)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 200,484<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 200,484">

5. 👁 watched, 0.6 s after click at 248,382<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 248,382">

6. 👁 watched, click at 76,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 76,712">

7. after: click at 248,382<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 248,382">

8. after: click at 572,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 572,712">

9. after: click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,271">

10. 👁 watched, 0.7 s after click at 200,484<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.7 s after click at 200,484">

11. 👁 watched, 1.3 s after click at 200,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.3 s after click at 200,484">

12. after: click at 200,484<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 200,484">

13. 👁 watched, 0.7 s after click at 248,382<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.7 s after click at 248,382">

14. 👁 watched, click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 840,712">

15. after: click at 248,382<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 248,382">

16. after: click at 76,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 76,712">

17. after: click at 572,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 572,712">

18. after: click at 227,271<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,271">

19. after: click at 200,484<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 200,484">

20. after: click at 248,382<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 248,382">

21. after: click at 572,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 572,712">

22. after: click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 840,712">

23. after: click at 227,271<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,271">

24. after: click at 200,484<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 200,484">

25. after: click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 950,712">

26. after: click at 227,382<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 227,382">

27. after: click at 155,324<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 155,324">

28. after: click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 950,712">

29. after: click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 227,508">

30. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 950,712">

31. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 950,712">

32. 👁 watched, click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 950,712">

33. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 950,712">

34. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 950,712">

35. 👁 watched, click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 950,712">

36. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 950,712">

37. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 950,712">

38. 👁 watched, click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 950,712">

39. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 950,712">

40. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 950,712">

41. 👁 watched, click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 950,712">

42. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 950,712">

43. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 950,712">

44. 👁 watched, click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 950,712">

45. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after click at 950,712">

46. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after click at 950,712">

47. 👁 watched, click at 840,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 840,712">

48. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 840,712">

49. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 2.1 s after click at 840,712">

50. 👁 watched, click at 840,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 840,712">

51. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 840,712">

52. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.1 s after click at 840,712">

53. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 3.1 s after click at 840,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="moving a feed's time back ten minutes: the final screen">
