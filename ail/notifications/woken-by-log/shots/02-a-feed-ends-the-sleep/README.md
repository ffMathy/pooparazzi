# WokenByLog · a feed ends the sleep

✅ **Holds.** With notifications allowed and a sleep running since 10:04 PM, logging Food once on Home's Feed sheet at 10:25 PM made the shade show "Woke up at 10:25 PM" (the shade's clock also says 10:25 PM) over "The feed ended the sleep · Slept 21m", which is the sleep's length from 10:04 PM to 10:25 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed ends the sleep
Given notifications allowed, and a sleep started 20 minutes ago
When the parent logs Food on Home's Feed sheet now
Then the shade shows "Woke up at" the time now, over "The feed ended the sleep · Slept" the sleep's length
```

**Test data**

- a running sleep started 20 minutes before install (10:04 PM), logged through the Logs box as "sleep 20m to now"
- notifications turned on for Pooparazzi through the shade's Manage screen
- one Food feed logged at 10:25 PM on Home's Feed sheet

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 357,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 159,576<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,576">

5. after: click at 258,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 258,712">

6. after: click at 159,143<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,143">

7. after: click at 281,116<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 281,116">

8. after: click at 357,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 357,712">

9. after: click at 258,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 258,712">

10. after: click at 159,143<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,143">

11. after: click at 281,116<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 281,116">

12. after: click at 53,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 53,712">

13. after: click at 53,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 53,712">

14. after: click at 85,553<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 85,553">

15. after: wait 1.5 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 1.5 s">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="a feed ends the sleep: the final screen">
