# WatchTime · swiping back from time keeps the time

✅ **Holds.** Time read "Feed · −5m" over 5:30 PM for a food feed logged at 5:35 PM. After the swipe right (the app's Back control, which it describes as "a swipe right"; a mouse drag across the watch had no effect), Logged is back reading "Food at 5:35 PM", the feed's own time, so nothing moved.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from time keeps the time
Given Time for a food feed, moved to "−5m"
When the parent swipes right
Then Logged is back reading "Food at" the feed's own time, and nothing moved
```

**Test data**

- a food feed logged on the watch at 5:35 PM, its time moved to −5m (5:30 PM) in Time without tapping Done
- two earlier food feeds logged on the watch at 5:34 PM and 5:35 PM while setting up

**Steps** (26)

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

11. 👁 watched, 0.5 s after click at 240,382<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.5 s after click at 240,382">

12. 👁 watched, 0.9 s after click at 240,382<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.9 s after click at 240,382">

13. 👁 watched, click at 76,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 76,712">

14. after: click at 240,382<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 240,382">

15. after: click at 227,271<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,271">

16. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.5 s after click at 227,484">

17. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.9 s after click at 227,484">

18. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.3 s after click at 227,484">

19. after: click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,484">

20. after: click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 840,712">

21. after: wait 0.5 s<br>
   <img src="step-21.png" width="512" alt="step 21: after: wait 0.5 s">

22. after: wait 0.3 s<br>
   <img src="step-22.png" width="512" alt="step 22: after: wait 0.3 s">

23. after: wait 0.3 s<br>
   <img src="step-23.png" width="512" alt="step 23: after: wait 0.3 s">

24. after: wait 0.3 s<br>
   <img src="step-24.png" width="512" alt="step 24: after: wait 0.3 s">

25. after: wait 0.3 s<br>
   <img src="step-25.png" width="512" alt="step 25: after: wait 0.3 s">

26. after: wait 0.3 s<br>
   <img src="step-26.png" width="512" alt="step 26: after: wait 0.3 s">

**The screen it ended on**, after: wait 0.3 s

<img src="final.png" width="512" alt="swiping back from time keeps the time: the final screen">
