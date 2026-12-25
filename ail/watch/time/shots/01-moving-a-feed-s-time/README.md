# WatchTime · moving a feed's time

✅ **Holds.** Tapping the time on Logged ('Food at 3:24 PM') opened Time, which reads "Feed" over "3:24 PM", with −5m, +5m and Done. When Time appeared, the screen reader list showed −5m, +5m and Done all disabled, and a tap on −5m in that first half second (clock at 0.3 s a step) moved nothing: it still reads "Feed", 3:24 PM, with no offset. Now −5m and Done are enabled, while +5m is still listed as "button, disabled", as the time is now (the watch's clock reads 3:24).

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

- a food feed logged on the watch at 3:24 PM, with its Logged screen open past its first second
- the simulator's clock set to 0.3 s a step, to see the half second when nothing can be tapped

**Steps** (29)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 227,271">

5. after: click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,271">

6. 👁 watched, 0.6 s after click at 76,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 76,712">

7. 👁 watched, 1.1 s after click at 76,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 76,712">

8. 👁 watched, click at 227,483<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 227,483">

9. 👁 watched, 0.5 s after click at 227,483<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.5 s after click at 227,483">

10. 👁 watched, 0.9 s after click at 227,483<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.9 s after click at 227,483">

11. 👁 watched, 1.3 s after click at 227,483<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.3 s after click at 227,483">

12. after: click at 76,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 76,712">

13. after: click at 841,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 841,712">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 950,712">

16. after: click at 240,382<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 240,382">

17. after: click at 155,324<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 155,324">

18. after: click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 950,712">

19. 👁 watched, 0.4 s after double-click at 155,345<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.4 s after double-click at 155,345">

20. 👁 watched, 0.7 s after double-click at 155,345<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.7 s after double-click at 155,345">

21. 👁 watched, 1 s after double-click at 155,345<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1 s after double-click at 155,345">

22. 👁 watched, 1.3 s after double-click at 155,345<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.3 s after double-click at 155,345">

23. 👁 watched, 1.6 s after double-click at 155,345<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after double-click at 155,345">

24. after: double-click at 155,345<br>
   <img src="step-24.png" width="512" alt="step 24: after: double-click at 155,345">

25. after: click at 841,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 841,712">

26. after: click at 76,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 76,712">

27. after: click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 950,712">

28. after: click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 950,712">

29. after: click at 240,382<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 240,382">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
