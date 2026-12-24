# HomeLamp · the Lamp counts the time since the last feed

✅ **Holds.** Right after logging a breast feed 75 minutes ago, the Lamp read "1h 15m" over "7:35 PM · Left → Right", spoken with "1 hour 15 minutes ago". Once the minute turned it reads "Last fed", "1h 16m", "7:35 PM · Left → Right", and is spoken "Last feed, breast, left then right, 1 hour 16 minutes ago, at 7:35 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp counts the time since the last feed
Given a breast feed logged 75 minutes ago, Left then Right
Then the Lamp reads the clock minutes since the feed ("1h 15m" right after it was logged, "1h 16m" once the minute turns), over the feed's time and "Left → Right"
And it is spoken "Last feed, breast, left then right," that duration "ago, at" the feed's time ("1 hour 15 minutes ago")
```

**Test data**

- typed “breast 1h15m”
- a new US install with one breast feed, Left then Right, logged 75 minutes ago (7:35 PM, logged at 8:50 PM)

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “breast 1h15m” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “breast 1h15m” at 630,489">

3. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.2 s after click at 359,712">

4. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.2 s after click at 359,712">

5. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.2 s after click at 359,712">

6. 👁 watched, 8.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.2 s after click at 359,712">

7. 👁 watched, wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 1 s">

8. 👁 watched, 5.2 s after wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 5.2 s after wait 1 s">

9. 👁 watched, 10.1 s after wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 10.1 s after wait 1 s">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="the Lamp counts the time since the last feed: the final screen">
