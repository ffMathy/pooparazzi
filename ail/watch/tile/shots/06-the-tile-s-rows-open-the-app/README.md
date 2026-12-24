# WatchTile · the tile's rows open the app

✅ **Holds.** Tapping the Tile's Feed row opened Feed type reading "Feed · 12:27 AM" with Breast, Bottle and Food while the clock read 12:27. Back on the Tile, tapping the Diaper row opened Diaper reading "Diaper · 12:27 AM" with Pee, Poop and Save while the clock reads 12:27. Both are stamped with the time of the tap.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the tile's rows open the app
Given the Tile
When the parent taps its Feed row, or its Diaper row
Then the app opens on Feed type, or on Diaper, stamped with the time of the tap
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 227,270<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,270">

4. after: click at 364,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 364,712">

**The screen it ended on**, after: click at 227,372

<img src="final.png" width="512" alt="the tile's rows open the app: the final screen">
