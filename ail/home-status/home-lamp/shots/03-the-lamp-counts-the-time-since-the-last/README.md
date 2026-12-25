# HomeLamp · the Lamp counts the time since the last feed

✅ **Holds.** The Lamp reads "Last fed" over "1h 16m" and "6:25 AM · Left → Right". The feed was set to 6:25 AM, 75 minutes before the Feed sheet's 7:40 AM, and the minute had turned to 7:41 AM by the time it was logged ("Synced with watch · 7:41 AM"), so 1h 16m is the clock minutes since the feed. "1h 15m" was not seen because the minute turned before the first screen after logging. It is spoken "Last feed, breast, left then right, 1 hour 16 minutes ago, at 6:25 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp counts the time since the last feed
Given a breast feed logged 75 minutes ago, Left then Right
Then the Lamp reads the clock minutes since the feed ("1h 15m" right after it was logged, "1h 16m" once the minute turns), over the feed's time and "Left → Right"
And it is spoken "Last feed, breast, left then right," that duration "ago, at" the feed's time ("1 hour 15 minutes ago")
```

**Test data**

- a new US install with onboarding skipped
- a breast feed, Left then Right, at 6:25 AM (75 minutes before 7:40 AM), logged through the Feed sheet

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 86,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 86,553">

6. after: click at 52,372<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,372">

7. after: click at 52,372<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,372">

8. after: click at 52,372<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 52,372">

9. after: click at 52,372<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 52,372">

10. after: click at 52,372<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 52,372">

11. after: click at 160,431<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,431">

12. after: click at 86,566<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 86,566">

13. after: click at 231,566<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 231,566">

14. 👁 watched, 1.1 s after click at 234,648<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 234,648">

15. 👁 watched, 2.1 s after click at 234,648<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 234,648">

16. 👁 watched, 3.1 s after click at 234,648<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 234,648">

**The screen it ended on**, after: click at 234,648

<img src="final.png" width="512" alt="the Lamp counts the time since the last feed: the final screen">
