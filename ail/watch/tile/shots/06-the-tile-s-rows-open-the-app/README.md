# WatchTile · the tile's rows open the app

✅ **Holds.** Tapping the Tile's Feed row opened Feed type titled "Feed · 4:15 PM" while the clock read 4:15. Tapping its Diaper row opened Diaper titled "Diaper · 4:16 PM", with Pee, Poop and Save, while the clock reads 4:16. Each is stamped with the time of its tap.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the tile's rows open the app
Given the Tile
When the parent taps its Feed row, or its Diaper row
Then the app opens on Feed type, or on Diaper, stamped with the time of the tap
```

**Test data**

- a sleep running since 4:10 PM when the Tile's rows were tapped

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 260,270<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 260,270">

4. after: click at 364,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 364,712">

**The screen it ended on**, after: click at 260,372

<img src="final.png" width="512" alt="the tile's rows open the app: the final screen">
