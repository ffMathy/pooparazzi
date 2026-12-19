# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After tapping Food on the Feed sheet nudged back to the sleep's own minute (10:50), Home's sleep button reads "Start sleep", there is no "Awake" row (the screen reader lists only Last feed, Today, Feed, Diaper and Start sleep), and Today reads "&lt;1m" sleep. History showed the 10:50 AM food feed and no sleep starting at 10:50, so the sleep was cancelled. A "Couldn't save · Tap to retry" banner is also on Home; the scenario doesn't mention it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- deleted an earlier 10:47–10:57 sleep from History, which blocked moving the start back
- a sleep started on Home and its start moved back to 10:50 AM in Edit
- a food feed at 10:50 AM (the sleep's own minute), logged with the Feed sheet after −15m and −5m

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,641">

3. after: click at 24,50<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 24,50">

4. after: click at 159,130<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,130">

5. after: click at 52,234<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 52,234">

6. after: click at 52,234<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,234">

7. after: click at 52,234<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,234">

8. after: click at 60,614<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 60,614">

9. after: click at 204,26<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 204,26">

10. after: click at 159,489<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,489">

11. after: click at 263,59<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 263,59">

12. after: click at 128,297<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 128,297">

13. after: click at 52,234<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 52,234">

14. after: click at 52,234<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 52,234">

15. after: click at 52,234<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 52,234">

16. after: click at 52,234<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 52,234">

17. after: click at 195,234<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 195,234">

18. after: click at 195,234<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 195,234">

19. after: wait 1 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 1 s">

20. after: click at 26,26<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 26,26">

21. after: click at 85,552<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 85,552">

22. after: click at 52,347<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 52,347">

23. after: click at 196,347<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 196,347">

24. after: click at 159,575<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 159,575">

25. after: click at 204,26<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 204,26">

**The screen it ended on**, after: click at 26,26

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
