# WatchTime · swiping back from time keeps the time

✅ **Holds.** Time read "Feed · −5m" over 9:25 PM. After one swipe right (the Back control), Logged is back reading "Food at 9:30 PM", the feed's own time, so the feed was not moved.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from time keeps the time
Given Time for a food feed, moved to "−5m"
When the parent swipes right
Then Logged is back reading "Food at" the feed's own time, and nothing moved
```

**Test data**

- a food feed logged at 9:30 PM on the watch from an earlier try, whose Logged closed before its time could be tapped
- a second food feed logged at 9:30 PM on the watch, its Time moved to −5m (9:25 PM) without tapping Done

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,271">

4. 👁 watched, click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,484">

5. 👁 watched, 0.7 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.7 s after click at 227,484">

6. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 227,484">

7. after: click at 227,271<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,271">

8. 👁 watched, 0.7 s after click at 227,382<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.7 s after click at 227,382">

9. 👁 watched, click at 76,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 76,712">

10. after: click at 227,382<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,382">

11. after: click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 840,712">

12. after: click at 227,271<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,271">

13. after: click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,484">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 227,382<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,382">

16. after: click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 155,324">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="swiping back from time keeps the time: the final screen">
