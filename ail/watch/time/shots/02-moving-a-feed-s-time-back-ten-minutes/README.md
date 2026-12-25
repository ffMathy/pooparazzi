# WatchTime · moving a feed's time back ten minutes

✅ **Holds.** After −5m twice, Time read "Feed · −10m" over 3:16 PM with the clock at 3:26, spoken "Feed, 3:16 PM, 10 minutes earlier". Done brought Logged back reading "Food at 3:16 PM". Once Logged closed, the Feed row read "10m" at 3:26. It now reads "12m" at 3:28 ("Last feed, food, 12 minutes ago, at 3:16 PM"), so it counts clock minutes since the moved time. The clock went past 3:27 between looks, so "11m" itself was not seen.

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

- a fresh watch (New watch) with one food feed logged at 3:26 PM, moved back to 3:16 PM
- the preview's clock stepped by hand while Logged and Time were open, then set back to real time

**Steps** (26)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,271">

4. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,271">

5. 👁 watched, click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 227,484">

6. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 227,484">

7. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 227,484">

8. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 227,484">

9. after: click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,271">

10. after: click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 840,712">

11. after: click at 572,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 572,712">

12. after: click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 840,712">

13. after: click at 227,271<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,271">

14. after: click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,484">

15. after: click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 950,712">

16. after: click at 250,382<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 250,382">

17. after: click at 155,324<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 155,324">

18. after: click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 155,324">

19. after: click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,508">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. after: click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 950,712">

22. after: click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 950,712">

23. after: click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 950,712">

24. after: click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 950,712">

25. 👁 watched, click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 840,712">

26. 👁 watched, 10.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 10.1 s after click at 840,712">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="moving a feed's time back ten minutes: the final screen">
