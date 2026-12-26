# WatchTile · the tile's background moves a running sleep's start

✅ **Holds.** Tapping the Tile's background, with the confirmation gone, opened Time reading "Asleep" over the sleep's start 12:23 PM, with −5m, +5m and Done. After one −5m (12:18 PM) and Done, Main reads "Asleep 5m" at 12:23, spoken "Asleep, 5 minutes, since 12:18 PM", with the "Woke up" button showing 5m.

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

- a sleep started from the Tile at 12:23 PM, its start then moved to 12:18 PM with −5m

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 227,508">

7. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 227,508">

8. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 227,508">

9. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 227,508">

10. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.6 s after click at 227,508">

11. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background moves a running sleep's start: the final screen">
