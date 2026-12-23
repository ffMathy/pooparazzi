# WatchTime · moving a sleep's start

❌ **Does not hold.** The first Then holds: after −5m twice and Done, Logged read "Asleep at 9:12 PM", 10 minutes before the 9:22 PM start. The second does not: with Logged closed, Main's clock reads 9:23 and the sleep is "since 9:12 PM", which is 11 clock minutes, but the title reads "Asleep 10m" (the Woke up button also says "10m"). It still read 10m after one more clock step. The spec says the title reads the clock minutes since the moved start, so it should be "Asleep 11m" once the clock has turned to 9:23.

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

- a sleep started on the watch at 9:22 PM, after resetting the phone and watch with New
- that sleep's start moved back 10 minutes to 9:12 PM

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 912,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 912,712">

5. after: click at 695,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 695,712">

6. after: click at 825,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 825,712">

7. after: click at 825,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 825,712">

8. after: click at 227,382<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,382">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 155,324">

11. after: click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,508">

12. after: click at 825,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 825,712">

13. after: click at 825,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 825,712">

14. after: click at 825,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 825,712">

15. after: click at 825,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 825,712">

16. after: click at 825,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 825,712">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="moving a sleep's start: the final screen">
