# RepeatFeed · the same feed again within five seconds

✅ **Holds.** After the second Food tap from the Feed sheet, the notice "Food" over "Already logged at 10:53 PM" (the first feed's time) showed where Today goes. About 2.5 s later (three 0.85 s steps) it is gone, and Today reads 1 feed, 0 pee, 0 poop, &lt;1m sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same feed again within five seconds
Given Food logged from the Feed sheet a moment ago
When the parent logs Food again from the Feed sheet, within five seconds of the first
Then the notice reads "Food" over "Already logged at" the first feed's time
And Today still counts 1 feed
And two seconds later the notice is gone
```

**Test data**

- a Food feed logged at 10:53 PM from the Feed sheet, then Food tapped again on the Feed sheet within 5 s (stepped clock)

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

6. after: click at 159,575<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,575">

7. after: click at 363,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 363,712">

8. after: click at 787,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 787,712">

9. after: click at 918,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 918,712">

10. after: click at 918,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 918,712">

11. after: click at 918,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 918,712">

12. after: click at 918,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 918,712">

13. after: click at 918,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 918,712">

14. 👁 watched, 0.6 s after click at 159,575<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 159,575">

15. 👁 watched, 1.1 s after click at 159,575<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 159,575">

16. 👁 watched, 1.6 s after click at 159,575<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 159,575">

17. 👁 watched, 2.1 s after click at 159,575<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 159,575">

18. 👁 watched, 2.6 s after click at 159,575<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.6 s after click at 159,575">

19. 👁 watched, 3.1 s after click at 159,575<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 159,575">

20. 👁 watched, 3.6 s after click at 159,575<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.6 s after click at 159,575">

21. 👁 watched, click at 918,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 918,712">

**The screen it ended on**, after: click at 159,575

<img src="final.png" width="512" alt="the same feed again within five seconds: the final screen">
