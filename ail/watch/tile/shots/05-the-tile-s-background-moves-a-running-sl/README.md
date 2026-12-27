# WatchTile · the tile's background moves a running sleep's start

✅ **Holds.** Tapping the Tile's background, with the confirmation gone, opened Time reading "Asleep" over 12:45 AM with −5m, +5m and Done. After −5m (start moved to 12:40 AM) and Done, Main at 12:45 reads "Asleep 5m", the clock minutes since 12:40 AM, and its sleep button reads "Woke up" over 5m.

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

- a sleep started from the Tile at 12:45 AM, its start then moved to 12:40 AM
- a food feed and a pee diaper at 12:39 AM, already logged before this scenario

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 227,464<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,464">

4. after: wait 11 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 11 s">

5. after: click at 227,150<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,150">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background moves a running sleep's start: the final screen">
