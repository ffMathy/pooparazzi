# WatchTile · the tile's rows open the app

✅ **Holds.** Tapping the Tile's Diaper row opened Diaper, reading "Diaper · 11:22 PM" with the watch's clock at 11:22 above it. Tapping the Tile's Feed row earlier opened Feed type stamped 11:22 PM, and the Face read 11:22 PM right after. Outside this scenario: the Tile read "Asleep 7m" for a sleep since 11:17 PM while the watch's clock read 11:22.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the tile's rows open the app
Given the Tile
When the parent taps its Feed row, or its Diaper row
Then the app opens on Feed type, or on Diaper, stamped with the time of the tap
```

**Test data**

- a sleep running since 11:17 PM, already there when this scenario began
- no feeds or diapers logged: Feed type and Diaper were only opened, not saved

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 364,712">

3. 👁 watched, 1.1 s after click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 364,712">

4. 👁 watched, 1.6 s after click at 364,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 364,712">

5. 👁 watched, click at 227,270<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 227,270">

6. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 227,270">

7. 👁 watched, 1 s after click at 227,270<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1 s after click at 227,270">

8. 👁 watched, 1.6 s after click at 227,270<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 227,270">

9. 👁 watched, click at 226,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 226,712">

10. 👁 watched, 0.6 s after click at 226,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 226,712">

11. 👁 watched, 1.1 s after click at 226,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 226,712">

12. 👁 watched, 1.6 s after click at 226,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 226,712">

13. 👁 watched, click at 364,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 364,712">

14. 👁 watched, 0.6 s after click at 364,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 364,712">

15. 👁 watched, 1.1 s after click at 364,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 364,712">

16. 👁 watched, 1.6 s after click at 364,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 364,712">

17. 👁 watched, click at 227,372<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 227,372">

18. 👁 watched, 0.6 s after click at 227,372<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 227,372">

19. 👁 watched, 1.1 s after click at 227,372<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 227,372">

20. 👁 watched, 1.6 s after click at 227,372<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 227,372">

21. 👁 watched, 2.1 s after click at 227,372<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 227,372">

**The screen it ended on**, after: click at 364,712

<img src="final.png" width="512" alt="the tile's rows open the app: the final screen">
