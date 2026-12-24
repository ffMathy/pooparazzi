# WatchTile · starting a sleep from the tile

✅ **Holds.** After one tap on Start sleep at 11:22 PM, the title read "Asleep · Undo" (time left out, as the spec allows where it does not fit), spoken "Asleep at 11:22 PM. Tap the tile to undo". The sleep button read "Woke up" over "just now", spoken "Woke up, end sleep, Asleep since 11:22 PM". The confirmation was still there at 10.1 s, and on the screen after that the title is "Asleep &lt;1m" with the confirmation gone.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: starting a sleep from the tile
Given the Tile, with the baby awake
When the parent taps Start sleep on it
Then the Tile's title reads "Asleep" and the time now, then "Undo" ("Asleep 9:05 AM · Undo"); where that does not fit the title, the time is left out ("Asleep · Undo" for 10:34 AM, on the English 12-hour clock)
And it is spoken "Asleep at" the time now ". Tap the tile to undo", with the time whatever the title shows
And its sleep button reads "Woke up" over how long asleep in clock minutes ("just now" within the start's minute), spoken "Woke up, end sleep, Asleep since" the time now
And ten seconds later the title is "Asleep" and how long in clock minutes ("Asleep <1m" within the start's minute), and the confirmation is gone
```

**Test data**

- a sleep started from the Tile at 11:22 PM, still running

**Steps** (12)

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

12. 👁 watched, 10.1 s after click at 227,464<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 10.1 s after click at 227,464">

**The screen it ended on**, after: click at 227,464

<img src="final.png" width="512" alt="starting a sleep from the tile: the final screen">
