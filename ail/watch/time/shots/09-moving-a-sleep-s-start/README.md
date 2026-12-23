# WatchTime · moving a sleep's start

✅ **Holds.** After tapping the time in Logged, −5m twice and Done, Logged read "Asleep at 10:28 PM", 10 minutes before the original 10:38 PM start. Once Logged closed, Main's title reads "Asleep 10m" with the clock at 10:38, and the screen reader says "Asleep, 10 minutes, since 10:28 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a sleep's start
Given Logged for a sleep started just now, after its first second
When the parent taps its time, taps −5m twice and Done
Then Logged reads "Asleep at" the time 10 minutes ago
And once Logged has closed, Main's title reads "Asleep" and the clock minutes since the moved start ("Asleep 10m" right then)
```

**Test data**

- a new watch with no earlier entries, its clock set to 0.85 s a step
- a sleep started on the watch at 10:38 PM, its start moved to 10:28 PM

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 695,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 695,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. after: click at 825,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 825,712">

6. after: click at 825,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 825,712">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: click at 825,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 825,712">

9. after: click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,508">

10. after: click at 825,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 825,712">

11. after: click at 825,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 825,712">

12. after: click at 825,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 825,712">

13. after: click at 825,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 825,712">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="moving a sleep's start: the final screen">
