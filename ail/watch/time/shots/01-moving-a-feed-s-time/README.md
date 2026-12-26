# WatchTime · moving a feed's time

✅ **Holds.** Tapping the time on Logged ("Food at 11:26 AM", after its first second) opened Time reading "Feed" over "11:26 AM", with −5m, +5m and Done. Right after it opened, all three buttons were listed as disabled and a tap on −5m was ignored (still "Feed", 11:26 AM). After that −5m and Done became enabled while +5m stayed disabled, and tapping +5m moved nothing: Time still reads "Feed" over 11:26 AM, the same as the clock.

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

- two food feeds logged on the watch at 11:26 AM; Time was opened from the second one's Logged
- the preview's clock set to 0.3 s a step, to see the first half second of Time

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.5 s after click at 227,484">

4. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.9 s after click at 227,484">

5. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.3 s after click at 227,484">

6. after: click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,484">

7. after: click at 841,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 841,712">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: wait 0.3 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.3 s">

10. 👁 watched, 0.4 s after click at 227,382<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.4 s after click at 227,382">

11. 👁 watched, 0.7 s after click at 227,382<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.7 s after click at 227,382">

12. 👁 watched, 1 s after click at 227,382<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1 s after click at 227,382">

13. 👁 watched, 1.3 s after click at 227,382<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.3 s after click at 227,382">

14. 👁 watched, click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 155,324">

15. 👁 watched, 0.4 s after click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.4 s after click at 155,324">

16. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.7 s after click at 155,324">

17. 👁 watched, 1 s after click at 155,324<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1 s after click at 155,324">

18. 👁 watched, click at 75,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 75,712">

19. 👁 watched, 0.4 s after click at 75,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.4 s after click at 75,712">

20. 👁 watched, 0.7 s after click at 75,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.7 s after click at 75,712">

21. 👁 watched, 1 s after click at 75,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1 s after click at 75,712">

22. 👁 watched, double-click at 155,345<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, double-click at 155,345">

23. 👁 watched, 0.4 s after double-click at 155,345<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.4 s after double-click at 155,345">

24. 👁 watched, 0.7 s after double-click at 155,345<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.7 s after double-click at 155,345">

25. 👁 watched, 1 s after double-click at 155,345<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1 s after double-click at 155,345">

26. 👁 watched, 1.3 s after double-click at 155,345<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.3 s after double-click at 155,345">

27. 👁 watched, 1.6 s after double-click at 155,345<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after double-click at 155,345">

28. after: click at 227,382<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 227,382">

29. after: click at 841,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 841,712">

30. after: click at 75,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 75,712">

31. after: click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 950,712">

32. after: click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 950,712">

33. after: click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 950,712">

34. after: click at 227,382<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 227,382">

35. 👁 watched, 0.4 s after click at 155,324<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.4 s after click at 155,324">

36. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.7 s after click at 155,324">

37. 👁 watched, 1 s after click at 155,324<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1 s after click at 155,324">

38. 👁 watched, 1.3 s after click at 155,324<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.3 s after click at 155,324">

39. 👁 watched, click at 299,324<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 299,324">

40. 👁 watched, 0.5 s after click at 299,324<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.5 s after click at 299,324">

41. 👁 watched, 0.9 s after click at 299,324<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.9 s after click at 299,324">

42. 👁 watched, 1.3 s after click at 299,324<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.3 s after click at 299,324">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
