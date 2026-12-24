# HomeLamp · the Lamp counts the time since the last feed

✅ **Holds.** Right after logging a breast feed (Left then Right) at 4:34 AM, 75 minutes before 5:49 AM, the Lamp reads "Last fed", "1h 15m" and "4:34 AM · Left → Right", and is spoken "Last feed, breast, left then right, 1 hour 15 minutes ago, at 4:34 AM". Earlier, a feed logged the same way at 4:33 AM (sheet opened at 5:48) read "1h 16m" once the clock was at 5:49, spoken "1 hour 16 minutes ago, at 4:33 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp counts the time since the last feed
Given a breast feed logged 75 minutes ago, Left then Right
Then the Lamp reads the clock minutes since the feed ("1h 15m" right after it was logged, "1h 16m" once the minute turns), over the feed's time and "Left → Right"
And it is spoken "Last feed, breast, left then right," that duration "ago, at" the feed's time ("1 hour 15 minutes ago")
```

**Test data**

- a breast feed, Left then Right, at 4:33 AM, set 75 minutes before 5:48 AM (read 1h 16m at 5:49 AM)
- a breast feed, Left then Right, at 4:34 AM, set 75 minutes before 5:49 AM (reads 1h 15m)

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 52,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,371">

7. after: click at 52,371<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,371">

8. after: click at 52,371<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 52,371">

9. after: click at 52,371<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 52,371">

10. after: click at 52,371<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 52,371">

11. after: click at 160,430<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,430">

12. after: click at 86,566<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 86,566">

13. after: click at 231,566<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 231,566">

14. after: click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 233,647">

15. after: wait 2 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 2 s">

16. after: click at 710,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 710,712">

17. after: click at 830,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 830,712">

18. after: click at 830,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 830,712">

19. after: click at 830,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 830,712">

20. after: click at 830,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 830,712">

21. after: click at 830,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 830,712">

22. after: click at 830,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 830,712">

23. after: click at 830,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 830,712">

24. after: click at 830,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 830,712">

25. after: click at 830,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="the Lamp counts the time since the last feed: the final screen">
