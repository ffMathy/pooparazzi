# WatchTime · moving a feed's time

✅ **Holds.** Tapping the time on Logged ("Food at 3:00 PM") opened Time, reading "Feed" over "3:00 PM" with −5m, +5m and Done. When it appeared all three buttons read disabled, and a tap on −5m within the half second was ignored. After that −5m and Done became enabled while +5m stayed "button, disabled" with the watch clock at 3:00, and tapping +5m moved nothing: it still reads "Feed" 3:00 PM.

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

- a food feed logged on the watch at 3:00 PM, its Time opened from Logged after the first second
- an earlier food feed logged at 2:58 PM while setting up, left unmoved
- the harness clock set to 0.3 s a step, to look inside the half second

**Steps** (51)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, click at 200,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 200,484">

5. 👁 watched, 0.6 s after click at 200,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 200,484">

6. 👁 watched, 1.1 s after click at 200,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 200,484">

7. 👁 watched, 1.6 s after click at 200,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 200,484">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. after: click at 695,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 695,712">

10. after: click at 825,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 825,712">

11. after: click at 825,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 825,712">

12. 👁 watched, 0.3 s after click at 250,382<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.3 s after click at 250,382">

13. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.5 s after click at 250,382">

14. 👁 watched, 0.7 s after click at 250,382<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.7 s after click at 250,382">

15. after: click at 250,382<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 250,382">

16. 👁 watched, 0.3 s after click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.3 s after click at 155,324">

17. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.5 s after click at 155,324">

18. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.7 s after click at 155,324">

19. after: click at 155,324<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 155,324">

20. after: click at 825,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 825,712">

21. 👁 watched, 0.3 s after double-click at 190,350<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.3 s after double-click at 190,350">

22. 👁 watched, 0.5 s after double-click at 190,350<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.5 s after double-click at 190,350">

23. 👁 watched, click at 825,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 825,712">

24. 👁 watched, 0.3 s after click at 825,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.3 s after click at 825,712">

25. 👁 watched, 0.5 s after click at 825,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.5 s after click at 825,712">

26. 👁 watched, 0.7 s after click at 825,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.7 s after click at 825,712">

27. after: double-click at 190,350<br>
   <img src="step-27.png" width="512" alt="step 27: after: double-click at 190,350">

28. 👁 watched, 0.3 s after click at 695,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.3 s after click at 695,712">

29. 👁 watched, 0.5 s after click at 695,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.5 s after click at 695,712">

30. 👁 watched, click at 75,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 75,712">

31. after: click at 695,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 695,712">

32. after: click at 825,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 825,712">

33. after: click at 825,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 825,712">

34. after: click at 825,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 825,712">

35. after: click at 250,382<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 250,382">

36. 👁 watched, 0.3 s after click at 155,324<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.3 s after click at 155,324">

37. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.5 s after click at 155,324">

38. 👁 watched, click at 75,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 75,712">

39. after: click at 155,324<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 155,324">

40. after: click at 75,712<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 75,712">

41. after: click at 227,271<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 227,271">

42. after: click at 825,712<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 825,712">

43. after: click at 200,484<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 200,484">

44. after: click at 825,712<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 825,712">

45. after: click at 825,712<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 825,712">

46. after: click at 825,712<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 825,712">

47. after: click at 250,382<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 250,382">

48. after: click at 155,324<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 155,324">

49. 👁 watched, 0.5 s after click at 299,324<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.5 s after click at 299,324">

50. 👁 watched, 0.9 s after click at 299,324<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.9 s after click at 299,324">

51. 👁 watched, 1.3 s after click at 299,324<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.3 s after click at 299,324">

**The screen it ended on**, after: click at 299,324

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
