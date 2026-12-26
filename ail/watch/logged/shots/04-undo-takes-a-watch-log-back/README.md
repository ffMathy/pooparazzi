# WatchLogged · undo takes a watch log back

✅ **Holds.** Tapping Undo on the food feed's Logged, after its first second, showed Undone reading "Undone". It still showed 0.85 s later, and by the second step (1.7 s, the first step past 1.5 s) Main was back with the Feed row reading "No feeds yet".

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

- a new watch with no logs
- a food feed logged on the watch at 11:17 AM, then undone

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.5 s after click at 227,484">

5. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 227,484">

6. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 227,484">

7. after: click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,484">

8. after: click at 841,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 841,712">

9. after: click at 572,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 572,712">

10. after: click at 841,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 841,712">

11. after: click at 952,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 952,712">

12. after: click at 952,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 952,712">

13. after: click at 952,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 952,712">

14. after: click at 240,508<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 240,508">

**The screen it ended on**, after: click at 952,712

<img src="final.png" width="512" alt="undo takes a watch log back: the final screen">
