# WatchTile · a fresh tile

✅ **Holds.** On a fresh install, opening the Tile from the watch face shows "No feeds yet" in the Feed row (bottle icon), "No diapers yet" in the Diaper row (diaper icon) and "Start sleep" on the bottom button. There is no title above the rows, and the screen reader list has only those three buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a fresh tile
Given a new install, with nothing logged
When the parent swipes to the Tile
Then it reads "No feeds yet" in the Feed row, "No diapers yet" in the Diaper row, and "Start sleep", with no title
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 912,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 912,712">

5. after: click at 226,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 226,712">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a fresh tile: the final screen">
