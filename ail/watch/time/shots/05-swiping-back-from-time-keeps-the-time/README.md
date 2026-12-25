# WatchTime · swiping back from time keeps the time

✅ **Holds.** Time read "Feed · −5m" over 9:14 AM. After one swipe right (the Back control), Logged is back reading "Food at 9:19 AM", the feed's own time as it read before Time was opened, so nothing moved.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from time keeps the time
Given Time for a food feed, moved to "−5m"
When the parent swipes right
Then Logged is back reading "Food at" the feed's own time, and nothing moved
```

**Test data**

- a food feed logged on the watch at 9:19 AM, moved to −5m (9:14 AM) in Time without tapping Done
- an earlier food feed logged at 9:18 AM, cleared with New watch before this run

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,271">

4. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,271">

5. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,271">

6. after: click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,271">

7. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.5 s after click at 227,484">

8. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.9 s after click at 227,484">

9. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.3 s after click at 227,484">

10. after: click at 227,484<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,484">

11. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.5 s after click at 250,382">

12. 👁 watched, 0.9 s after click at 250,382<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.9 s after click at 250,382">

13. 👁 watched, click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 840,712">

14. after: click at 250,382<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 250,382">

15. after: click at 572,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 572,712">

16. after: click at 227,271<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,271">

17. after: click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 840,712">

18. after: wait 0.3 s<br>
   <img src="step-18.png" width="512" alt="step 18: after: wait 0.3 s">

19. after: click at 250,382<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 250,382">

20. after: click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 155,324">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="swiping back from time keeps the time: the final screen">
