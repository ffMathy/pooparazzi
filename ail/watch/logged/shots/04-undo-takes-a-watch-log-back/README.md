# WatchLogged · undo takes a watch log back

✅ **Holds.** Tapping Undo on Logged ("Food at 8:45 AM"), more than a second after it appeared, showed Undone reading "Undone". Two clock steps of 0.85 s later (about 1.7 s) Main is back, with the Feed row reading "No feeds yet".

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

- a watch reset with New watch, with no feeds logged
- a food feed logged on the watch at 8:45 AM, then taken back with Undo
- the preview's clock set to 0.85 s a step, so Logged and Undone could be seen between actions

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,484">

5. 👁 watched, 0.4 s after click at 227,508<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.4 s after click at 227,508">

6. 👁 watched, 0.7 s after click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.7 s after click at 227,508">

7. 👁 watched, 1 s after click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1 s after click at 227,508">

8. 👁 watched, 1.3 s after click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 227,508">

9. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 227,508">

10. 👁 watched, 1.9 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.9 s after click at 227,508">

11. 👁 watched, 2.2 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.2 s after click at 227,508">

12. 👁 watched, 2.5 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.5 s after click at 227,508">

13. 👁 watched, 2.8 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.8 s after click at 227,508">

14. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 227,508">

15. after: click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,508">

16. after: click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 840,712">

17. after: click at 572,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 572,712">

18. after: click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 840,712">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. after: click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,508">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undo takes a watch log back: the final screen">
