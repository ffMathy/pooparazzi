# WatchTime · moving a feed's time

✅ **Holds.** Tapping the time on Logged opened Time, reading "Feed" over 12:14 PM (the feed's time, same as the clock), with −5m, +5m and Done. Just after it opened, with the clock at 0.3 s a step, the screen reader listed all three buttons as disabled, and a tap on −5m at once moved nothing: it still reads "Feed" 12:14 PM with no offset. Now −5m and Done are enabled, while +5m is still "button, disabled". An earlier double-click did move the time to "Feed · −5m", but that was with the clock at 0.85 s a step, where one step is longer than the half second.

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

- a food feed logged on the watch at 12:14 PM, its time left unmoved

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 0.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.5 s">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

6. after: click at 248,382<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 248,382">

7. after: click at 75,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 75,712">

8. after: click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 950,712">

9. 👁 watched, 0.3 s after click at 248,382<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.3 s after click at 248,382">

10. 👁 watched, 0.5 s after click at 248,382<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.5 s after click at 248,382">

11. 👁 watched, 0.7 s after click at 248,382<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.7 s after click at 248,382">

12. 👁 watched, 0.9 s after click at 248,382<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.9 s after click at 248,382">

13. 👁 watched, 1.1 s after click at 248,382<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 248,382">

14. 👁 watched, 1.3 s after click at 248,382<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.3 s after click at 248,382">

15. 👁 watched, wait 0.7 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, wait 0.7 s">

16. after: click at 248,382<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 248,382">

17. after: click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 950,712">

18. 👁 watched, 0.3 s after double-click at 155,345<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.3 s after double-click at 155,345">

19. 👁 watched, 0.5 s after double-click at 155,345<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.5 s after double-click at 155,345">

20. 👁 watched, 0.7 s after double-click at 155,345<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.7 s after double-click at 155,345">

21. 👁 watched, 0.9 s after double-click at 155,345<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.9 s after double-click at 155,345">

22. 👁 watched, 1.1 s after double-click at 155,345<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after double-click at 155,345">

23. 👁 watched, 1.3 s after double-click at 155,345<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.3 s after double-click at 155,345">

24. 👁 watched, 1.5 s after double-click at 155,345<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.5 s after double-click at 155,345">

25. after: double-click at 155,345<br>
   <img src="step-25.png" width="512" alt="step 25: after: double-click at 155,345">

26. after: click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 840,712">

27. after: click at 75,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 75,712">

28. after: click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 950,712">

29. after: click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 950,712">

30. after: click at 248,382<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 248,382">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
