# HomeLamp · the Lamp counts the time since the last feed

✅ **Holds.** The feed was logged at 1:32 PM with now at 2:47 PM, 75 minutes earlier. The Lamp first showed "1h 15m" over "1:32 PM · Left → Right". Its spoken form was "Last feed, breast, left then right, 1 hour 15 minutes ago, at 1:32 PM". Once the minute turned, the hero reads "1h 16m" over the same line. TalkBack now reads "Last feed, breast, left then right, 1 hour 16 minutes ago, at 1:32 PM".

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
- a fresh US install with one breast feed, left then right, logged 75 minutes earlier (Mon 21 Dec 1:32 PM, with now at 2:47 PM)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “breast 1h15m” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “breast 1h15m” at 640,519">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. 👁 watched, 5.2 s after wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 5.2 s after wait 1 s">

5. 👁 watched, 10.2 s after wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 10.2 s after wait 1 s">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="the Lamp counts the time since the last feed: the final screen">
