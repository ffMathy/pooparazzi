# WatchTile · the tile's background moves a running sleep's start

✅ **Holds.** Tapping the Tile's background with the sleep running and its confirmation gone opened Time reading "Asleep" over the sleep's start, 4:58 AM, with −5m, +5m and Done. After −5m (4:53 AM) and Done, Main reads "Asleep 5m" at clock 4:58, spoken "Asleep, 5 minutes, since 4:53 AM", with "Woke up" over 5m on the sleep button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the tile's background moves a running sleep's start
Given a sleep started from the Tile, its confirmation gone
When the parent taps the Tile's background
Then the app opens on Time reading "Asleep" over the sleep's start, with −5m, +5m and Done
And after −5m and Done, Main reads "Asleep" and the clock minutes since the moved start, with "Woke up"
```

**Test data**

- a sleep started from the Tile at 4:58 AM, its start then moved to 4:53 AM with −5m

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1.1 s after click at 227,494">

3. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 227,494">

4. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3.1 s after click at 227,494">

5. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 4.1 s after click at 227,494">

6. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 5.1 s after click at 227,494">

7. 👁 watched, 6.1 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.1 s after click at 227,494">

8. 👁 watched, 7.1 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 7.1 s after click at 227,494">

9. 👁 watched, 8.1 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 8.1 s after click at 227,494">

10. 👁 watched, 9.1 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 9.1 s after click at 227,494">

11. 👁 watched, wait 2 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, wait 2 s">

12. after: click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,494">

13. after: wait 2 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 2 s">

14. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 227,508">

15. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,508">

16. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 227,508">

17. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 227,508">

18. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.6 s after click at 227,508">

19. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 227,508">

20. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.6 s after click at 227,508">

21. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 4.1 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="the tile's background moves a running sleep's start: the final screen">
