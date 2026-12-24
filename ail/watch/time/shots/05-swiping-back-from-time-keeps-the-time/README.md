# WatchTime · swiping back from time keeps the time

✅ **Holds.** Time read "Feed · −5m" over 7:23 AM; after one Back (the swipe right), Logged is back reading "Food at 7:28 AM", the feed's own time as it read before Time was opened, so nothing moved.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from time keeps the time
Given Time for a food feed, moved to "−5m"
When the parent swipes right
Then Logged is back reading "Food at" the feed's own time, and nothing moved
```

**Test data**

- a food feed logged on the watch at 7:28 AM, moved to −5m (7:23 AM) in Time without tapping Done
- the phone set out of reach and the clock slowed to 0.85 s a step with the test window's buttons

**Steps** (18)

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

8. 👁 watched, 0.4 s after click at 250,382<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.4 s after click at 250,382">

9. 👁 watched, 0.7 s after click at 250,382<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.7 s after click at 250,382">

10. 👁 watched, click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 840,712">

11. after: click at 250,382<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 250,382">

12. 👁 watched, 0.6 s after click at 76,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 76,712">

13. 👁 watched, 1.1 s after click at 76,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 76,712">

14. 👁 watched, wait 0.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, wait 0.5 s">

15. after: click at 76,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 76,712">

16. after: wait 0.3 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 0.3 s">

17. after: click at 227,382<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,382">

18. after: click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 155,324">

**The screen it ended on**, after: wait 0.3 s

<img src="final.png" width="512" alt="swiping back from time keeps the time: the final screen">
