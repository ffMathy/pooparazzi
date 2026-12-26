# WatchTime · swiping back from time keeps the time

✅ **Holds.** Time read "Feed · −5m" over 8:26 PM; after Back (described in the app as a swipe right) Logged is back reading "Food at 8:31 PM", the feed's own time as Logged showed it before Time was opened, so nothing moved.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from time keeps the time
Given Time for a food feed, moved to "−5m"
When the parent swipes right
Then Logged is back reading "Food at" the feed's own time, and nothing moved
```

**Test data**

- a fresh watch (New watch) with the phone out of reach and the clock stepped at 0.85 s a step
- a food feed logged on the watch at 8:31 PM, its time moved to −5m (8:26 PM) in Time without tapping Done

**Steps** (19)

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

8. after: click at 227,382<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,382">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. after: click at 572,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 572,712">

11. after: click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 840,712">

12. after: click at 227,271<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,271">

13. after: click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,484">

14. after: click at 227,382<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,382">

15. after: click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 155,324">

16. after: wait 0.3 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 0.3 s">

17. 👁 watched, 0.4 s after click at 75,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.4 s after click at 75,712">

18. 👁 watched, 0.7 s after click at 75,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.7 s after click at 75,712">

19. 👁 watched, 1 s after click at 75,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1 s after click at 75,712">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="swiping back from time keeps the time: the final screen">
