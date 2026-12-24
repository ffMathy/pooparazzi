# WatchTime · swiping back from time keeps the time

✅ **Holds.** Time read "Feed · −5m" over 12:51 AM; after one swipe right (Back), Logged is back reading "Food at 12:56 AM", the feed's own time, with "Synced with phone · 12:56 AM", so nothing moved.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from time keeps the time
Given Time for a food feed, moved to "−5m"
When the parent swipes right
Then Logged is back reading "Food at" the feed's own time, and nothing moved
```

**Test data**

- a food feed logged on the watch at 12:55 AM (its Logged closed before its time could be tapped)
- a food feed logged on the watch at 12:56 AM, its Time moved to −5m (12:51 AM) without tapping Done

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. 👁 watched, 0.5 s after click at 200,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.5 s after click at 200,484">

5. 👁 watched, 0.9 s after click at 200,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 200,484">

6. 👁 watched, 1.3 s after click at 200,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 200,484">

7. after: click at 200,484<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 200,484">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. after: wait 0.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.5 s">

10. after: wait 0.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.5 s">

11. after: click at 227,382<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,382">

12. after: wait 0.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.5 s">

13. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 75,712">

14. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 75,712">

15. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 75,712">

16. 👁 watched, 2.1 s after click at 75,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 75,712">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="swiping back from time keeps the time: the final screen">
