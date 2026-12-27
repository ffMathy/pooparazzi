# WatchTile · starting a sleep from the tile

❌ **Does not hold.** Right after tapping Start sleep, the sleep button reads "Woke up" over "3d 17h" on every watched screen and still now. The spec says it reads how long asleep in clock minutes ("just now" within the start's minute), and the button itself is spoken "Asleep since 2:53 AM", the sleep just started. The title "Asleep 2:53 AM · Undo", its spoken "Asleep at 2:53 AM. Tap the tile to undo" and the button's spoken text are as specified. The Diaper row has the same mismatch: it shows "3d 17h" but is spoken "Last diaper 1 minute ago". So the Tile's ticking times seem to use a different clock from the app's; whether that is the app or the test harness's moved clock is not visible from here. The title ten seconds later was not checked, as this line already fails.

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

- a sleep started from the Tile at 2:53 AM, still running

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,464<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,464">

3. 👁 watched, 1.1 s after click at 227,464<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,464">

4. 👁 watched, 1.6 s after click at 227,464<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 227,464">

5. 👁 watched, 2.1 s after click at 227,464<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 227,464">

6. 👁 watched, 2.6 s after click at 227,464<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.6 s after click at 227,464">

7. 👁 watched, 3.1 s after click at 227,464<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 227,464">

**The screen it ended on**, after: click at 227,464

<img src="final.png" width="512" alt="starting a sleep from the tile: the final screen">
