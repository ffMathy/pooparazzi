# WatchTile · starting a sleep from the tile

✅ **Holds.** Right after the single tap on Start sleep, the watched screens showed the confirmation title with Undo, spoken with the time 10:21 AM and "Tap the tile to undo", and the sleep button turned to "Woke up" over "just now", spoken "Woke up, end sleep, Asleep since 10:21 AM". After the ten seconds the title reads "Asleep &lt;1m" (spoken "Asleep, less than a minute"), the confirmation and Undo are gone, and the button still reads "Woke up" / "just now".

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

- a sleep started from the Tile at 10:21 AM, still running

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1.1 s after click at 227,464<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1.1 s after click at 227,464">

3. 👁 watched, 2.1 s after click at 227,464<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 227,464">

4. 👁 watched, 3.1 s after click at 227,464<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3.1 s after click at 227,464">

5. 👁 watched, 4.1 s after click at 227,464<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 4.1 s after click at 227,464">

6. 👁 watched, 5.1 s after click at 227,464<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 5.1 s after click at 227,464">

7. 👁 watched, 6.1 s after click at 227,464<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.1 s after click at 227,464">

8. 👁 watched, 7.1 s after click at 227,464<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 7.1 s after click at 227,464">

9. 👁 watched, 8.1 s after click at 227,464<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 8.1 s after click at 227,464">

10. 👁 watched, 9.1 s after click at 227,464<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 9.1 s after click at 227,464">

11. 👁 watched, wait 0.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, wait 0.5 s">

12. 👁 watched, 1.1 s after wait 0.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after wait 0.5 s">

13. 👁 watched, 2.1 s after wait 0.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after wait 0.5 s">

14. 👁 watched, 3.1 s after wait 0.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after wait 0.5 s">

15. 👁 watched, 4.1 s after wait 0.5 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after wait 0.5 s">

**The screen it ended on**, after: click at 227,464

<img src="final.png" width="512" alt="starting a sleep from the tile: the final screen">
