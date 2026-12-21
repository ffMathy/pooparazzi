# HomeLamp · the Lamp counts the time since the last feed

✅ **Holds.** The Lamp shows "Last fed" over the hero "1h 16m". The feed was logged at 6:01 PM, 75 minutes before 19:16, and the scenario allows "1h 16m" once the minute turns. The line under it reads "6:01 PM · Left → Right". TalkBack reads it as "Last feed, breast, left then right, 1 hour 16 minutes ago, at 6:01 PM · button", which matches the hero. Caveat: no screen showed "1h 15m" right after logging, so this assumes the minute had already turned. The "Couldn't save" badge is the harness's no-Play-services notice and is not part of this scenario.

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
- a breast feed logged 1h15m before now (6:01 PM on Mon 21 Dec, logged at 19:16), Left then Right, on a new US install

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “breast 1h15m” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “breast 1h15m” at 640,519">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. 👁 watched, 10.2 s after wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 10.2 s after wait 1 s">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="the Lamp counts the time since the last feed: the final screen">
