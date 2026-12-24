# WatchTime · swiping back from time keeps the time

✅ **Holds.** Time read "Feed · −5m" over 12:19 PM; after one swipe right (Back), Logged is back reading "Food at 12:24 PM", the feed's own time, so nothing moved.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from time keeps the time
Given Time for a food feed, moved to "−5m"
When the parent swipes right
Then Logged is back reading "Food at" the feed's own time, and nothing moved
```

**Test data**

- an earlier food feed logged on the watch at 12:24 PM, left as it was
- a second food feed logged on the watch at 12:24 PM, its time moved to −5m (12:19 PM) in Time but not confirmed with Done
- the clock slowed to 0.85 s a step so Logged stayed open between actions

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,484">

5. after: click at 248,382<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 248,382">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. after: click at 76,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 76,712">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. after: click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,484">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. after: click at 248,382<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 248,382">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="swiping back from time keeps the time: the final screen">
