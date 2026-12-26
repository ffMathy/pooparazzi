# WatchTime · swiping back from time keeps the time

✅ **Holds.** Time read "Feed · −5m" over 7:05 PM; after Back (which the app labels as a swipe right), Logged is back reading "Food at 7:10 PM", the feed's own time, so nothing moved. An earlier mouse drag across the watch had no visible effect, so the swipe was performed with the Back control.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from time keeps the time
Given Time for a food feed, moved to "−5m"
When the parent swipes right
Then Logged is back reading "Food at" the feed's own time, and nothing moved
```

**Test data**

- a food feed logged on the watch at 7:10 PM, moved to −5m in Time but not confirmed with Done
- an earlier food feed logged on the watch at 7:09 PM, left over from a first try

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. 👁 watched, 0.5 s after click at 227,483<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.5 s after click at 227,483">

5. 👁 watched, 0.9 s after click at 227,483<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 227,483">

6. 👁 watched, 1.3 s after click at 227,483<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 227,483">

7. after: click at 227,483<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,483">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. after: wait 0.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.5 s">

10. after: wait 0.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.5 s">

11. after: click at 227,382<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,382">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

13. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 75,712">

14. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 75,712">

15. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 75,712">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="swiping back from time keeps the time: the final screen">
