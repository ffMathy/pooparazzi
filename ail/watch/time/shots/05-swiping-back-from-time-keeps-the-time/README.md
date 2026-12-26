# WatchTime · swiping back from time keeps the time

✅ **Holds.** Time read "Feed · −5m" over 6:03 AM; after swiping right (the app's Back, which its legend describes as a swipe right), Logged is back reading "Food at 6:08 AM", the feed's own time, so nothing moved.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from time keeps the time
Given Time for a food feed, moved to "−5m"
When the parent swipes right
Then Logged is back reading "Food at" the feed's own time, and nothing moved
```

**Test data**

- a food feed logged on the watch at 6:08 AM, moved to −5m (6:03 AM) in Time without tapping Done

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

5. 👁 watched, click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 227,484">

6. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.5 s after click at 227,484">

7. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.9 s after click at 227,484">

8. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 227,484">

9. after: click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,271">

10. 👁 watched, 0.5 s after click at 227,382<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.5 s after click at 227,382">

11. 👁 watched, 0.9 s after click at 227,382<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.9 s after click at 227,382">

12. 👁 watched, click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 840,712">

13. after: click at 227,382<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,382">

14. after: click at 572,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 572,712">

15. after: click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 840,712">

16. after: click at 227,271<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,271">

17. after: click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,484">

18. after: click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 950,712">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

20. after: click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 155,324">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="swiping back from time keeps the time: the final screen">
