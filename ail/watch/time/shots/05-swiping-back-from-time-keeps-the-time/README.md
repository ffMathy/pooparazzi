# WatchTime · swiping back from time keeps the time

✅ **Holds.** Time read "Feed · −5m" over 10:22 PM. After the swipe right (the simulator's Back control, labelled "Back: a swipe right"; a mouse drag across the watch had done nothing visible), Logged is back reading "Food at 10:27 PM", the feed's own time as Logged showed it before Time was opened, so nothing moved.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from time keeps the time
Given Time for a food feed, moved to "−5m"
When the parent swipes right
Then Logged is back reading "Food at" the feed's own time, and nothing moved
```

**Test data**

- a new watch with a food feed logged at 10:27 PM
- that feed's time moved to −5m (10:22 PM) in Time, without tapping Done
- the simulator's clock set to 0.85 s a step

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,483<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,483">

5. after: click at 240,381<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 240,381">

6. after: click at 695,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 695,712">

7. after: click at 572,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 572,712">

8. after: click at 695,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 695,712">

9. after: click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,271">

10. after: click at 227,483<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,483">

11. after: click at 825,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 825,712">

12. after: click at 825,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 825,712">

13. after: click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 155,324">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="swiping back from time keeps the time: the final screen">
