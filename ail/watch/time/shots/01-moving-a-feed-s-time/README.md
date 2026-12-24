# WatchTime · moving a feed's time

✅ **Holds.** Tapping the time on Logged ("Food at 10:26 PM", after its first second) opened Time reading "Feed" over "10:26 PM", with −5m, +5m and Done. Right after opening, the screen reader panel listed all three buttons as disabled, and a tap on −5m then moved nothing: it still reads "Feed", 10:26 PM. Now −5m and Done are enabled, while +5m is still "button, disabled", as the time is now.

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

- a food feed logged on the watch at 10:25 PM
- two food feeds logged on the watch at 10:26 PM, the last one used for this scenario
- the simulator's clock set to 0.3 s a step, to see the first half second

**Steps** (26)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.5 s after click at 227,484">

4. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.9 s after click at 227,484">

5. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.3 s after click at 227,484">

6. after: click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,484">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. after: click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,484">

10. 👁 watched, 0.3 s after click at 227,382<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.3 s after click at 227,382">

11. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 227,382">

12. 👁 watched, 0.8 s after click at 227,382<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.8 s after click at 227,382">

13. 👁 watched, 1.1 s after click at 227,382<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,382">

14. 👁 watched, 1.3 s after click at 227,382<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.3 s after click at 227,382">

15. 👁 watched, click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 840,712">

16. after: click at 227,382<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,382">

17. after: click at 75,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 75,712">

18. after: click at 227,271<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,271">

19. after: click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,484">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. after: click at 240,382<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 240,382">

22. after: click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 840,712">

23. after: click at 75,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 75,712">

24. after: click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 950,712">

25. after: click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 950,712">

26. after: click at 240,382<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 240,382">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
