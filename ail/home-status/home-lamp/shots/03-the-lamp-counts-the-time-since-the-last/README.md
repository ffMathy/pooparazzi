# HomeLamp · the Lamp counts the time since the last feed

✅ **Holds.** Right after logging, the Lamp read "1h 15m" and was spoken "1 hour 15 minutes ago". Once the minute turned it reads "Last fed" over "1h 16m" and the line "5:22 AM · Left → Right". TalkBack reads "Last feed, breast, left then right, 1 hour 16 minutes ago, at 5:22 AM", which matches the feed's time 05:22 logged at 06:37.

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
- a breast feed, Left then Right, logged at 5:22 AM, 75 minutes before now (6:37 AM) on a fresh US install

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “breast 1h15m” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “breast 1h15m” at 640,519">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several">

**The screen it ended on**, after: wait 15 s

<img src="final.png" width="512" alt="the Lamp counts the time since the last feed: the final screen">
