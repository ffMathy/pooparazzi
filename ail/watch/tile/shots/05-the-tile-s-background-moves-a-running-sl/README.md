# WatchTile · the tile's background moves a running sleep's start

✅ **Holds.** With a sleep started from the Tile at 1:20 PM and its confirmation gone (title "Asleep 2m"), tapping the Tile's background opened Time reading "Asleep" over 1:20 PM, with −5m, +5m and Done. One tap on −5m moved the start to 1:17 PM (3 minutes, not 5, and −5m was then disabled). After Done, Main at 1:21 reads "Asleep 4m", spoken "Asleep, 4 minutes, since 1:17 PM", which is the clock minutes since the moved start, with "Woke up" over 4m.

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

- a sleep started from the Tile at 1:20 PM, its start moved to 1:17 PM with −5m, still running

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1.1 s after click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1.1 s after click at 364,712">

3. 👁 watched, click at 227,470<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 227,470">

4. 👁 watched, 2.1 s after click at 227,470<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 227,470">

5. 👁 watched, 4.1 s after click at 227,470<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 4.1 s after click at 227,470">

6. 👁 watched, 6.1 s after click at 227,470<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 227,470">

7. 👁 watched, 8.1 s after click at 227,470<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 8.1 s after click at 227,470">

8. 👁 watched, click at 227,150<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 227,150">

9. 👁 watched, 1.1 s after click at 227,150<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,150">

10. 👁 watched, wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, wait 1 s">

11. after: click at 364,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 364,712">

12. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,508">

13. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 227,508">

14. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background moves a running sleep's start: the final screen">
