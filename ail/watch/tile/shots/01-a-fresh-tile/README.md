# WatchTile · a fresh tile

✅ **Holds.** On the Tile of a fresh install, the Feed row reads "No feeds yet", the Diaper row reads "No diapers yet" and the bottom button reads "Start sleep". The space above the rows is empty, and the screen reader list holds only those three buttons, so there is no title.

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

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

**The screen it ended on**, after: click at 363,712

<img src="final.png" width="512" alt="a fresh tile: the final screen">
