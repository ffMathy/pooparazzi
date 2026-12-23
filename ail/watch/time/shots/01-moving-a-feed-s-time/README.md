# WatchTime · moving a feed's time

✅ **Holds.** After tapping Logged's time (Food at 10:19 PM), Time reads "Feed" over 10:19 PM, with −5m, +5m and Done. Just after it opened (clock stepped at 0.3 s) all three buttons were listed as disabled and an immediate tap on −5m was ignored. After that −5m and Done became enabled, while +5m stays "button, disabled", and tapping it left the time at 10:19 PM.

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

- a food feed logged at 10:18 PM (first try, not moved)
- a food feed logged at 10:19 PM, whose time was opened from Logged and not moved

**Steps** (34)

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

9. 👁 watched, 0.3 s after click at 240,382<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.3 s after click at 240,382">

10. 👁 watched, 0.5 s after click at 240,382<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.5 s after click at 240,382">

11. 👁 watched, 0.7 s after click at 240,382<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.7 s after click at 240,382">

12. 👁 watched, 0.9 s after click at 240,382<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.9 s after click at 240,382">

13. 👁 watched, 1.1 s after click at 240,382<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 240,382">

14. 👁 watched, 1.3 s after click at 240,382<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.3 s after click at 240,382">

15. 👁 watched, click at 75,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 75,712">

16. after: click at 240,382<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 240,382">

17. after: click at 695,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 695,712">

18. after: click at 227,271<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,271">

19. after: click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,484">

20. after: click at 825,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 825,712">

21. 👁 watched, 0.3 s after click at 240,382<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.3 s after click at 240,382">

22. 👁 watched, 0.5 s after click at 240,382<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.5 s after click at 240,382">

23. 👁 watched, 0.7 s after click at 240,382<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.7 s after click at 240,382">

24. after: click at 240,382<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 240,382">

25. 👁 watched, 0.3 s after click at 155,324<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.3 s after click at 155,324">

26. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.5 s after click at 155,324">

27. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.7 s after click at 155,324">

28. after: click at 155,324<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 155,324">

29. after: click at 695,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 695,712">

30. after: click at 75,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 75,712">

31. after: click at 825,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 825,712">

32. after: click at 825,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 825,712">

33. after: click at 240,382<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 240,382">

34. after: click at 155,324<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 155,324">

**The screen it ended on**, after: click at 299,324

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
