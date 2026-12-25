# WatchTime · swiping back from time keeps the time

✅ **Holds.** Time read "Feed · −5m" over 4:09 AM. After one swipe right (the Back control), Logged is back reading "Food at 4:14 AM", the feed's own time from before the move, so nothing moved.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: swiping back from time keeps the time
Given Time for a food feed, moved to "−5m"
When the parent swipes right
Then Logged is back reading "Food at" the feed's own time, and nothing moved
```

**Test data**

- a food feed logged on a fresh watch at 4:14 AM, its time moved to −5m (4:09 AM) in Time without tapping Done

**Steps** (27)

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

7. 👁 watched, 0.7 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.7 s after click at 227,484">

8. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 227,484">

9. after: click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,484">

10. after: click at 841,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 841,712">

11. after: click at 572,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 572,712">

12. after: click at 841,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 841,712">

13. after: click at 227,271<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,271">

14. after: click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,484">

15. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 950,712">

16. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 950,712">

17. 👁 watched, click at 227,382<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 227,382">

18. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 227,382">

19. 👁 watched, 1.1 s after click at 227,382<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 227,382">

20. 👁 watched, click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 155,324">

21. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 155,324">

22. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 155,324">

23. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 155,324">

24. after: click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 950,712">

25. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 75,712">

26. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 75,712">

27. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 75,712">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="swiping back from time keeps the time: the final screen">
