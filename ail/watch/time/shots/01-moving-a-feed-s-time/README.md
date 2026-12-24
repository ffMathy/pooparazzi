# WatchTime · moving a feed's time

✅ **Holds.** Tapping the time on Logged ("Food at 5:27 PM", after its first second) opened Time, reading "Feed" over "5:27 PM" with −5m, +5m and Done. When it first appeared, −5m, +5m and Done were all disabled, and a −5m tap within the first half second was ignored (still "Feed", 5:27 PM). After that −5m and Done became enabled, while +5m stayed disabled ("5 minutes later · button, disabled") and tapping it moved nothing.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a feed's time
Given Logged for a food feed logged just now, after its first second
When the parent taps its time
Then Time reads "Feed" over the feed's time, with −5m, +5m and Done
And +5m can't be tapped, as the time is now, and for half a second nothing can be tapped
```

**Test data**

- a food feed logged on the watch at 5:27 PM
- the simulator's clock set to 0.3 s a step, to see the first half second

**Steps** (47)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. 👁 watched, 0.7 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.7 s after click at 227,484">

6. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 227,484">

7. after: click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,484">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. after: click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 950,712">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. 👁 watched, 0.3 s after click at 250,380<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.3 s after click at 250,380">

12. 👁 watched, 0.5 s after click at 250,380<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.5 s after click at 250,380">

13. 👁 watched, 0.7 s after click at 250,380<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.7 s after click at 250,380">

14. 👁 watched, 0.9 s after click at 250,380<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.9 s after click at 250,380">

15. 👁 watched, 1.1 s after click at 250,380<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 250,380">

16. 👁 watched, 1.3 s after click at 250,380<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.3 s after click at 250,380">

17. after: click at 250,380<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 250,380">

18. 👁 watched, 0.3 s after click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.3 s after click at 155,324">

19. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.5 s after click at 155,324">

20. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.7 s after click at 155,324">

21. 👁 watched, 0.9 s after click at 155,324<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.9 s after click at 155,324">

22. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 155,324">

23. 👁 watched, click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 840,712">

24. 👁 watched, 0.3 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.3 s after click at 840,712">

25. 👁 watched, 0.5 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.5 s after click at 840,712">

26. 👁 watched, click at 75,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 75,712">

27. 👁 watched, 0.4 s after click at 75,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.4 s after click at 75,712">

28. 👁 watched, 0.7 s after click at 75,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.7 s after click at 75,712">

29. 👁 watched, click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 950,712">

30. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.4 s after click at 950,712">

31. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.7 s after click at 950,712">

32. 👁 watched, click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 950,712">

33. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.4 s after click at 950,712">

34. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.7 s after click at 950,712">

35. 👁 watched, click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 950,712">

36. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.4 s after click at 950,712">

37. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.7 s after click at 950,712">

38. 👁 watched, click at 250,380<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 250,380">

39. 👁 watched, 0.4 s after click at 250,380<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.4 s after click at 250,380">

40. 👁 watched, 0.7 s after click at 250,380<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.7 s after click at 250,380">

41. 👁 watched, click at 155,324<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 155,324">

42. 👁 watched, 0.4 s after click at 155,324<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.4 s after click at 155,324">

43. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.7 s after click at 155,324">

44. 👁 watched, click at 299,324<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 299,324">

45. 👁 watched, 0.4 s after click at 299,324<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.4 s after click at 299,324">

46. 👁 watched, 0.7 s after click at 299,324<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.7 s after click at 299,324">

47. 👁 watched, 1 s after click at 299,324<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1 s after click at 299,324">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
