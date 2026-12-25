# WatchTile · the tile's background moves a running sleep's start

✅ **Holds.** With the confirmation gone, tapping the Tile's background opened Time reading "Asleep" over 10:14 AM, with −5m, +5m and Done. −5m moved the start to 10:12 AM (only 2 minutes, after which −5m was disabled, apparently limited by an earlier sleep's end). After Done, Main at 10:14 reads "Asleep 2m", spoken "Asleep, 2 minutes, since 10:12 AM", with "Woke up" over 2m: the clock minutes since the moved start.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the tile's background moves a running sleep's start
Given a sleep started from the Tile, its confirmation gone
When the parent taps the Tile's background
Then the app opens on Time reading "Asleep" over the sleep's start, with −5m, +5m and Done
And after −5m and Done, Main reads "Asleep" and the clock minutes since the moved start, with "Woke up"
```

**Test data**

- a sleep started from the Tile at 10:14 AM, its start then moved to 10:12 AM with −5m
- already logged in the app: a food feed at 10:03 AM and a pee diaper at 10:04 AM

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 11 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 11 s">

3. after: click at 227,150<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,150">

4. after: click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 155,324">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background moves a running sleep's start: the final screen">
