# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After tapping Food on the Feed sheet nudged back to the sleep's start minute (1:22 PM, was 1:42 PM), Home shows "Last fed 20m, 1:22 PM · Food". The sleep button reads "Start sleep", and there is no "Awake" row. Today reads 1 feed, 0 pee, 0 poop and "&lt;1m" sleep, as with nothing slept. The screen-reader list on the right still names the Feed sheet, but the screenshot shows it closed, so I took that list to be from before the tap.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- a sleep started at 1:22 PM, nudged back 20 minutes from 1:42 PM (clock standing still)
- a food feed at 1:22 PM, nudged back 20 minutes on the Feed sheet, logged during that sleep

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. after: click at 52,592<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,592">

7. after: click at 196,592<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 196,592">

8. after: click at 266,592<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 266,592">

9. after: click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 233,647">

10. after: click at 85,552<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 85,552">

11. after: click at 382,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 382,712">

12. after: click at 160,429<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,429">

13. after: click at 288,22<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 288,22">

14. after: click at 159,641<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,641">

15. after: wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 1 s">

16. after: click at 196,592<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 196,592">

17. after: click at 233,647<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 233,647">

18. after: click at 85,552<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 85,552">

19. after: click at 52,347<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 52,347">

20. after: click at 776,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 776,712">

21. after: click at 382,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 382,712">

22. after: click at 160,429<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 160,429">

23. after: click at 288,22<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 288,22">

24. after: click at 159,641<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 159,641">

25. after: click at 52,592<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 52,592">

26. after: click at 196,592<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 196,592">

27. after: click at 233,647<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 233,647">

28. after: click at 85,552<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 85,552">

29. after: click at 52,347<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 52,347">

30. after: click at 196,347<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 196,347">

**The screen it ended on**, after: click at 159,575

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
