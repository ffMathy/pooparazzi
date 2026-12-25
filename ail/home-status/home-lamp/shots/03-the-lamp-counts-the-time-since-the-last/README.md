# HomeLamp · the Lamp counts the time since the last feed

✅ **Holds.** The Lamp reads "Last fed", "1h 16m", over "12:33 PM · Left → Right". The feed was set to 75 minutes before 1:48 PM, and the watch sync line now says 1:49 PM, so the minute has turned and 76 clock minutes is the "1h 16m" the scenario expects. The "1h 15m" reading was not seen, because the minute turned before the first look at the Lamp after saving. TalkBack reads "Last feed, breast, left then right, 1 hour 16 minutes ago, at 12:33 PM", which matches the spoken form with the same duration and time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp counts the time since the last feed
Given a breast feed logged 75 minutes ago, Left then Right
Then the Lamp reads the clock minutes since the feed ("1h 15m" right after it was logged, "1h 16m" once the minute turns), over the feed's time and "Left → Right"
And it is spoken "Last feed, breast, left then right," that duration "ago, at" the feed's time ("1 hour 15 minutes ago")
```

**Test data**

- a clean US install with onboarding skipped
- a breast feed, Left then Right, at 12:33 PM, set 75 minutes back from 1:48 PM with five taps on -15m

**Steps** (13)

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

11. after: click at 160,430<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,430">

12. after: click at 87,566<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 87,566">

13. after: click at 231,566<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 231,566">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="the Lamp counts the time since the last feed: the final screen">
