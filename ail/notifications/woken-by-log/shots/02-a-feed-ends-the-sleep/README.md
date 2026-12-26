# WokenByLog · a feed ends the sleep

✅ **Holds.** After logging Food at 8:50 AM, the shade shows "Woke up at 8:50 AM" over "The feed ended the sleep · Slept 21m", which matches the sleep's length from 8:29 to 8:50 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed ends the sleep
Given notifications allowed, and a sleep started 20 minutes ago
When the parent logs Food on Home's Feed sheet now
Then the shade shows "Woke up at" the time now, over "The feed ended the sleep · Slept" the sleep's length
```

**Test data**

- a fresh US install with a running sleep started 20 minutes before (8:29 AM)
- notifications turned on in the phone's system settings
- a Food feed logged at 8:50 AM on Home's Feed sheet, which ended the sleep at 21m

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 159,576<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,576">

5. after: click at 258,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 258,712">

6. after: click at 53,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 53,712">

7. after: click at 289,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 289,27">

8. after: scroll down at 159,500<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 159,500">

9. after: click at 159,205<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,205">

10. after: click at 281,116<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 281,116">

11. after: click at 53,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 53,712">

12. after: click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 359,712">

13. after: click at 289,27<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 289,27">

14. after: scroll down at 159,500<br>
   <img src="step-14.png" width="512" alt="step 14: after: scroll down at 159,500">

15. after: click at 159,183<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,183">

16. after: click at 281,116<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 281,116">

17. after: click at 53,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 53,712">

18. after: click at 26,27<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 26,27">

19. after: wait 1.5 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 1.5 s">

20. after: click at 85,553<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 85,553">

21. after: wait 1.5 s<br>
   <img src="step-21.png" width="512" alt="step 21: after: wait 1.5 s">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="a feed ends the sleep: the final screen">
