# WatchTile · the tile's background moves a running sleep's start

✅ **Holds.** With the confirmation gone, tapping the Tile's background opened the app on Time reading "Asleep" over 1:58 AM, with −5m, +5m and Done. After one −5m (1:53 AM) and Done, Main at 1:59 reads "Asleep 6m", the clock minutes since 1:53 AM, with "Woke up" over 6m; the screen reader says "Asleep, 6 minutes, since 1:53 AM".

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

- a sleep started from the Tile at 1:58 AM, its start moved to 1:53 AM with −5m

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. 👁 watched, 1.1 s after click at 227,464<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,464">

4. 👁 watched, 2.1 s after click at 227,464<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 227,464">

5. 👁 watched, 3.1 s after click at 227,464<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 227,464">

6. 👁 watched, 4.1 s after click at 227,464<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 227,464">

7. 👁 watched, 5.1 s after click at 227,464<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 5.1 s after click at 227,464">

8. 👁 watched, 6.1 s after click at 227,464<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 6.1 s after click at 227,464">

9. 👁 watched, 7.1 s after click at 227,464<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 7.1 s after click at 227,464">

10. 👁 watched, 8.1 s after click at 227,464<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 8.1 s after click at 227,464">

11. 👁 watched, 9.1 s after click at 227,464<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 9.1 s after click at 227,464">

12. 👁 watched, wait 2 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, wait 2 s">

13. after: click at 227,464<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,464">

14. after: click at 227,150<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,150">

15. after: click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 155,324">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background moves a running sleep's start: the final screen">
