# WatchTime · moving a feed's time

✅ **Holds.** Tapping the time on Logged ("Food at 4:06 AM", after its first second) opened Time reading "Feed" over "4:06 AM", with −5m, +5m and Done. TalkBack lists "5 minutes later" as disabled, and tapping +5m left the time at 4:06 AM. The time was opened with a double-click whose second tap fell over −5m within the first half second (clock at 0.3 s a step): it was ignored, and Time still read "Feed" 4:06 AM with no offset.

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

- a food feed logged on the watch at 4:03 AM, used for earlier tries at the half-second check
- a food feed logged on the watch at 4:06 AM, whose time was tapped on Logged after its first second

**Steps** (43)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,484">

5. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.5 s after click at 227,484">

6. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.9 s after click at 227,484">

7. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 227,484">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: click at 249,382<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 249,382">

13. after: click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 155,324">

14. after: click at 76,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 76,712">

15. after: click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 950,712">

16. after: click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 950,712">

17. after: click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 840,712">

18. after: click at 76,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 76,712">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. after: click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 950,712">

22. after: click at 155,324<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 155,324">

23. after: click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 840,712">

24. after: click at 76,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 76,712">

25. 👁 watched, 0.3 s after double-click at 205,350<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.3 s after double-click at 205,350">

26. 👁 watched, 0.5 s after double-click at 205,350<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.5 s after double-click at 205,350">

27. 👁 watched, 0.7 s after double-click at 205,350<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.7 s after double-click at 205,350">

28. 👁 watched, 0.9 s after double-click at 205,350<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.9 s after double-click at 205,350">

29. 👁 watched, click at 76,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 76,712">

30. after: double-click at 205,350<br>
   <img src="step-30.png" width="512" alt="step 30: after: double-click at 205,350">

31. after: click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 840,712">

32. after: click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 840,712">

33. after: click at 227,271<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 227,271">

34. after: click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 950,712">

35. after: click at 227,484<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 227,484">

36. after: click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 950,712">

37. after: click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 950,712">

38. after: click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 950,712">

39. after: click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 950,712">

40. 👁 watched, 0.3 s after click at 299,324<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.3 s after click at 299,324">

41. 👁 watched, 0.6 s after click at 299,324<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 299,324">

42. 👁 watched, 0.8 s after click at 299,324<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.8 s after click at 299,324">

43. 👁 watched, 1.1 s after click at 299,324<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 299,324">

**The screen it ended on**, after: click at 299,324

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
