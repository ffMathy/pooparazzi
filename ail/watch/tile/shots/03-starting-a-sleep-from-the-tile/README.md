# WatchTile · starting a sleep from the tile

✅ **Holds.** After the tap on Start sleep at 8:20 AM, the watched screens showed the title "Asleep 8:20 AM · Undo", spoken "Asleep at 8:20 AM. Tap the tile to undo", and the sleep button "Woke up" over "just now", spoken "Woke up, end sleep, Asleep since 8:20 AM". More than ten seconds later the title reads "Asleep 1m" (the clock minute has turned since the start), the button reads "Woke up" over "1m", and the confirmation with Undo is gone. Note for the reviewer: an earlier tap at (227,464) had no visible effect for 10 s, and the Face then said "No sleep yet"; the cause is unknown. After reopening the Tile, a single tap at (227,500) started the sleep.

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

- a sleep started from the Tile at 8:20 AM, still running

**Steps** (29)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. 👁 watched, 1.1 s after click at 227,464<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,464">

4. 👁 watched, 2.1 s after click at 227,464<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 227,464">

5. 👁 watched, 3.1 s after click at 227,464<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 227,464">

6. 👁 watched, 4.1 s after click at 227,464<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 227,464">

7. 👁 watched, 5.1 s after click at 227,464<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 5.1 s after click at 227,464">

8. 👁 watched, 6.1 s after click at 227,464<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 6.1 s after click at 227,464">

9. 👁 watched, 7.1 s after click at 227,464<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 7.1 s after click at 227,464">

10. 👁 watched, 8.1 s after click at 227,464<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 8.1 s after click at 227,464">

11. 👁 watched, 9.1 s after click at 227,464<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 9.1 s after click at 227,464">

12. 👁 watched, click at 226,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 226,712">

13. 👁 watched, 1.1 s after click at 226,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 226,712">

14. 👁 watched, click at 364,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 364,712">

15. 👁 watched, 1.1 s after click at 364,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 364,712">

16. 👁 watched, click at 227,500<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 227,500">

17. 👁 watched, 1.1 s after click at 227,500<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 227,500">

18. 👁 watched, 2.1 s after click at 227,500<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 227,500">

19. 👁 watched, 3.1 s after click at 227,500<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 227,500">

20. 👁 watched, 4.1 s after click at 227,500<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.1 s after click at 227,500">

21. 👁 watched, 5.1 s after click at 227,500<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 5.1 s after click at 227,500">

22. 👁 watched, 6.1 s after click at 227,500<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 6.1 s after click at 227,500">

23. 👁 watched, 7.1 s after click at 227,500<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 7.1 s after click at 227,500">

24. 👁 watched, 8.1 s after click at 227,500<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 8.1 s after click at 227,500">

25. 👁 watched, 9.1 s after click at 227,500<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 9.1 s after click at 227,500">

26. 👁 watched, wait 1 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, wait 1 s">

27. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after wait 1 s">

28. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after wait 1 s">

29. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 3.1 s after wait 1 s">

**The screen it ended on**, after: click at 227,464

<img src="final.png" width="512" alt="starting a sleep from the tile: the final screen">
