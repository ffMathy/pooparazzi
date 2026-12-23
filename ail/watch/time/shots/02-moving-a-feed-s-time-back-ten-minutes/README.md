# WatchTime · moving a feed's time back ten minutes

❌ **Does not hold.** The last Then fails. After Logged closed, Main's clock reads 9:05 and the feed was moved to 8:54 PM, so the Feed row should read the clock minutes since then, "11m" (the spec: "10m" right then, "11m" once the minute turns). It reads "10m", spoken "Last feed, food, 10 minutes ago, at 8:54 PM", and still did after one more clock step. The minute had already turned to 9:05 while Time was open. The other lines held: Time read "Feed · −10m" over 8:54 PM, spoken "Feed, 8:54 PM, 10 minutes earlier", and Logged came back reading "Food at 8:54 PM".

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

- a new watch with no earlier entries, its clock stepped at 0.85 s a step
- a food feed logged on the watch at 9:04 PM, moved back to 8:54 PM with −5m twice and Done

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.5 s after click at 227,484">

5. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 227,484">

6. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 227,484">

7. after: click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,484">

8. 👁 watched, 0.4 s after click at 227,382<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.4 s after click at 227,382">

9. 👁 watched, 0.7 s after click at 227,382<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.7 s after click at 227,382">

10. 👁 watched, click at 572,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 572,712">

11. after: click at 227,382<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,382">

12. after: click at 695,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 695,712">

13. after: click at 227,271<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,271">

14. after: click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,484">

15. after: click at 825,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 825,712">

16. after: click at 227,382<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,382">

17. after: click at 155,324<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 155,324">

18. after: click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 155,324">

19. after: click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,508">

20. after: click at 825,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 825,712">

21. after: click at 825,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 825,712">

22. after: click at 825,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 825,712">

23. after: click at 825,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 825,712">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="moving a feed's time back ten minutes: the final screen">
