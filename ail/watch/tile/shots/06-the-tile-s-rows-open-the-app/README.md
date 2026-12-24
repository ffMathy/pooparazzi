# WatchTile · the tile's rows open the app

✅ **Holds.** Tapping the Tile's Feed row opened Feed type stamped "Feed · 11:24 PM", and tapping its Diaper row opened Diaper (Pee, Poop, Save) stamped "Diaper · 11:24 PM". Each time the watch clock at the top read 11:24, and the watch face also read 11:24 PM, so both stamps are the time of the tap.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the tile's rows open the app
Given the Tile
When the parent taps its Feed row, or its Diaper row
Then the app opens on Feed type, or on Diaper, stamped with the time of the tap
```

**Test data**

- a sleep running since 11:19 PM, and a feed and a diaper logged a few minutes before, all left by earlier scenarios; nothing new was logged

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 2 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 2 s">

3. 👁 watched, 0.6 s after click at 270,270<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 270,270">

4. 👁 watched, 1.1 s after click at 270,270<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 270,270">

5. 👁 watched, 1.6 s after click at 270,270<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 270,270">

6. 👁 watched, click at 364,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 364,712">

7. 👁 watched, 0.6 s after click at 364,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 364,712">

8. 👁 watched, 1.1 s after click at 364,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 364,712">

9. 👁 watched, 1.6 s after click at 364,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 364,712">

10. 👁 watched, click at 270,372<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 270,372">

11. 👁 watched, 0.6 s after click at 270,372<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 270,372">

12. 👁 watched, 1.1 s after click at 270,372<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 270,372">

13. 👁 watched, 1.6 s after click at 270,372<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 270,372">

14. 👁 watched, click at 226,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 226,712">

15. 👁 watched, 0.6 s after click at 226,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 226,712">

16. 👁 watched, 1.1 s after click at 226,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 226,712">

17. 👁 watched, click at 364,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 364,712">

18. 👁 watched, 0.6 s after click at 364,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 364,712">

19. 👁 watched, 1.1 s after click at 364,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 364,712">

20. 👁 watched, 1.6 s after click at 364,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 364,712">

21. 👁 watched, click at 270,372<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 270,372">

22. 👁 watched, 0.6 s after click at 270,372<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 270,372">

23. 👁 watched, 1.1 s after click at 270,372<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 270,372">

24. 👁 watched, 1.6 s after click at 270,372<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 270,372">

25. 👁 watched, 2.1 s after click at 270,372<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 270,372">

**The screen it ended on**, after: click at 270,270

<img src="final.png" width="512" alt="the tile's rows open the app: the final screen">
