# WatchLogged · undo takes a watch log back

✅ **Holds.** With Logged showing "Food at 7:00 PM" and Undo live after its first second, one tap on Undo showed "Undone". After 1.5 s passed, plus one 0.3 s clock step for the screen to update, Main is back and the Feed row reads "No feeds yet" (spoken "Feed. No feeds yet").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undo takes a watch log back
Given Logged for a food feed, after its first second
When the parent taps Undo
Then Undone reads "Undone"
And a second and a half later Main is back, the Feed row reading "No feeds yet"
```

**Test data**

- a fresh install of phone and watch with no logs
- a food feed logged on the watch at 7:00 PM, taken back with Undo (done twice: first at 0.85 s/step, where "Undone" was not caught on a screen, then at 0.3 s/step)

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. after: click at 957,453<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 957,453">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

6. after: click at 951,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 951,712">

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. after: click at 951,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 951,712">

9. after: click at 951,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 951,712">

10. after: click at 951,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 951,712">

11. after: click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,508">

12. after: click at 951,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 951,712">

13. after: click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 840,712">

14. after: click at 227,271<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,271">

15. after: click at 951,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 951,712">

16. after: click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,484">

17. after: click at 951,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 951,712">

18. after: click at 951,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 951,712">

19. after: click at 951,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 951,712">

20. after: click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,508">

**The screen it ended on**, after: click at 951,712

<img src="final.png" width="512" alt="undo takes a watch log back: the final screen">
