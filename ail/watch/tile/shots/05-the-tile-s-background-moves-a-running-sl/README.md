# WatchTile · the tile's background moves a running sleep's start

✅ **Holds.** Tapping the Tile's background, with the confirmation gone, opened Time reading "Asleep" over 11:24 PM with −5m, +5m and Done. After one −5m (11:19 PM) and Done, Main at 11:24 reads "Asleep 5m", spoken "Asleep, 5 minutes, since 11:19 PM", and its sleep button reads "Woke up" over 5m.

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

- a sleep started from the Tile at 11:24 PM, its start then moved to 11:19 PM

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. 👁 watched, 2.1 s after click at 227,464<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 227,464">

4. 👁 watched, 4.1 s after click at 227,464<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 227,464">

5. 👁 watched, 6.1 s after click at 227,464<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 227,464">

6. 👁 watched, 8.1 s after click at 227,464<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 227,464">

7. 👁 watched, wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 1.5 s">

8. after: click at 227,464<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,464">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,508">

11. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 227,508">

12. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background moves a running sleep's start: the final screen">
