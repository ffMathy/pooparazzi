# WatchTile · the tile's background moves a running sleep's start

✅ **Holds.** With the confirmation gone, tapping the Tile's background opened Time reading "Asleep" over 6:47 AM, with −5m, +5m and Done. After −5m (6:42 AM) and Done, Main at 6:48 reads "Asleep 6m", spoken "Asleep, 6 minutes, since 6:42 AM", and the sleep button reads "Woke up" over 6m.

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

- a sleep started from the Tile at 6:47 AM, its start moved to 6:42 AM with −5m, still running

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 227,465<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,465">

4. after: wait 11 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 11 s">

5. after: click at 227,150<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,150">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background moves a running sleep's start: the final screen">
