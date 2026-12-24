# WatchTime · moving a feed's time back ten minutes

✅ **Holds.** After tapping −5m twice, Time read "Feed · −10m" over 7:13 AM with the clock at 7:23, spoken "Feed, 7:13 AM, 10 minutes earlier". After Done, Logged was back reading "Food at 7:13 AM". Once Logged closed, Main at 7:23 shows the Feed row reading "10m", spoken "Last feed, food, 10 minutes ago, at 7:13 AM".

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

- a new watch with no entries, its clock stepped at 0.85 s a step
- a food feed logged on the watch at 7:23 AM, moved back to 7:13 AM

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. after: click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,484">

6. after: click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 950,712">

7. after: click at 227,382<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,382">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 950,712">

12. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 950,712">

13. 👁 watched, click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 950,712">

14. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 950,712">

15. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 950,712">

16. 👁 watched, click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 950,712">

17. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 950,712">

18. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 950,712">

19. 👁 watched, click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 950,712">

20. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 950,712">

21. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 950,712">

22. 👁 watched, click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 950,712">

23. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 950,712">

24. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 950,712">

25. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="moving a feed's time back ten minutes: the final screen">
