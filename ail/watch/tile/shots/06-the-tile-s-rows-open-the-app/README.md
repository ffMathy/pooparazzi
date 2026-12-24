# WatchTile · the tile's rows open the app

✅ **Holds.** Tapping the Tile's Feed row opened the app on Feed type, stamped "Feed · 8:27 AM" with the watch clock at 8:27. Tapping the Tile's Diaper row opened the app on Diaper, stamped "Diaper · 8:27 AM" with the watch clock at 8:27, showing Pee, Poop and Save.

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

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,270">

4. 👁 watched, 1.1 s after click at 227,270<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,270">

5. 👁 watched, 1.6 s after click at 227,270<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,270">

6. 👁 watched, click at 364,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 364,712">

7. 👁 watched, 0.6 s after click at 364,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 364,712">

8. 👁 watched, 1.1 s after click at 364,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 364,712">

9. 👁 watched, 1.6 s after click at 364,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 364,712">

10. 👁 watched, click at 227,372<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 227,372">

11. 👁 watched, 0.6 s after click at 227,372<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 227,372">

12. 👁 watched, 1.1 s after click at 227,372<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,372">

13. 👁 watched, 1.6 s after click at 227,372<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 227,372">

14. 👁 watched, 2.1 s after click at 227,372<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 227,372">

**The screen it ended on**, after: click at 227,270

<img src="final.png" width="512" alt="the tile's rows open the app: the final screen">
