# WatchTile · the tile's background opens logged with undo at once

✅ **Holds.** After Start sleep on the Tile (title "Asleep 2:54 AM · Undo"), tapping the Tile's background opened Logged "Asleep at 2:54 AM" with Undo. Undo was tapped right away and worked: "Undone" showed, then Main, which now reads "No feeds yet", "No diapers yet" and "Start sleep", with no sleep running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the tile's background opens logged with undo at once
Given a sleep just started from the Tile
When the parent taps the Tile's background
Then the app opens on Logged "Asleep at" the sleep's start, where Undo can be tapped at once
And a tap on Undo there takes the sleep back: "Undone", then Main with "Start sleep" and nothing running
```

**Test data**

- a new watch with nothing logged, on the 0.85 s step clock
- a sleep started from the Tile at 2:54 AM, then undone from Logged

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 227,465<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,465">

5. 👁 watched, 0.6 s after click at 227,197<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,197">

6. 👁 watched, 1.1 s after click at 227,197<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,197">

7. 👁 watched, 1.6 s after click at 227,197<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 227,197">

8. after: click at 227,197<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,197">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. after: click at 572,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 572,712">

11. after: click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 840,712">

12. after: click at 364,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 364,712">

13. after: click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 950,712">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,508">

16. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 950,712">

17. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 950,712">

18. 👁 watched, 3.1 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="the tile's background opens logged with undo at once: the final screen">
