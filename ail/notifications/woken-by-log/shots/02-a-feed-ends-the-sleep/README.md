# WokenByLog · a feed ends the sleep

✅ **Holds.** With notifications allowed and a sleep running since 12:22 PM, logging Food once on Home's Feed sheet at 12:42 PM ended the sleep. The shade, with its clock at 12:42 PM, shows "Woke up at 12:42 PM" over "The feed ended the sleep · Slept 20m", as the scenario says.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed ends the sleep
Given notifications allowed, and a sleep started 20 minutes ago
When the parent logs Food on Home's Feed sheet now
Then the shade shows "Woke up at" the time now, over "The feed ended the sleep · Slept" the sleep's length
```

**Test data**

- a fresh US install with a sleep started 20 minutes ago (12:22 PM), still running
- Allow notifications turned on in the phone's notification settings
- a Food feed logged at 12:42 PM on Home's Feed sheet, which ended the sleep

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: wait 2 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 2 s">

5. after: click at 258,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 258,712">

6. after: click at 159,143<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,143">

7. after: click at 281,116<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 281,116">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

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

15. after: click at 159,576<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,576">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="a feed ends the sleep: the final screen">
