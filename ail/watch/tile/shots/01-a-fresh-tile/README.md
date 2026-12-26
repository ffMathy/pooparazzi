# WatchTile · a fresh tile

✅ **Holds.** On a fresh install, the Tile opened from the watch face shows "No feeds yet" in the Feed row, "No diapers yet" in the Diaper row and "Start sleep" on the bottom button. No title is shown above the rows, and the screen reader lists only those three buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a fresh tile
Given a new install, with nothing logged
When the parent swipes to the Tile
Then it reads "No feeds yet" in the Feed row, "No diapers yet" in the Diaper row, and "Start sleep", with no title
```

**Test data**

- a fresh install of phone and watch (the phone's New: US), with nothing logged

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.6 s after click at 359,712">

4. 👁 watched, click at 912,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 912,712">

5. 👁 watched, 1.6 s after click at 912,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 912,712">

6. 👁 watched, click at 226,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 226,712">

7. 👁 watched, 0.8 s after click at 226,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.8 s after click at 226,712">

8. 👁 watched, click at 364,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 364,712">

9. 👁 watched, 0.9 s after click at 364,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.9 s after click at 364,712">

10. 👁 watched, 1.7 s after click at 364,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.7 s after click at 364,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a fresh tile: the final screen">
