# WatchTile · the tile's background moves a running sleep's start

✅ **Holds.** Tapping the Tile's background (title "Asleep 10m", confirmation gone) opened the app on Time, reading "Asleep" over 8:16 PM with −5m, +5m and Done. After one −5m (8:11 PM) and Done, Main at 8:26 reads "Asleep 15m", the clock minutes since the moved start, with "Woke up" over 15m; the screen reader says "Asleep, 15 minutes, since 8:11 PM".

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

- a sleep started from the Tile at 8:16 PM, left running for 10 minutes until its confirmation was gone

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 950,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 950,712">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="the tile's background moves a running sleep's start: the final screen">
