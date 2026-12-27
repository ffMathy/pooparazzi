# ReviewPrompt · a new install is not asked

✅ **Holds.** On a fresh install with its first run skipped and a 21-minute sleep started and ended, Home sat idle for over 5 s (Awake &lt;1m, 21m sleep today, Start sleep offered, no sheet open). No "Enjoying Pooparazzi?" dialog showed on any watched screen or on the final one.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install is not asked
Given a new install, its first run skipped, with a sleep started and ended
When Home is idle
Then no "Enjoying Pooparazzi?" shows
```

**Test data**

- a fresh US install with its first run skipped
- one sleep of 21 minutes, started and ended on Home (8:30 PM to 8:51 PM)

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 288,23<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 288,23">

3. after: click at 356,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 356,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 160,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,641">

7. after: click at 159,378<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,378">

8. after: click at 234,648<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 234,648">

9. after: click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,641">

10. after: wait 1.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1.5 s">

11. after: click at 264,589<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 264,589">

12. after: let 20 min pass<br>
   <img src="step-12.png" width="512" alt="step 12: after: let 20 min pass">

13. after: click at 160,641<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,641">

14. after: wait 1.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 1.5 s">

15. 👁 watched, 1.2 s after click at 234,648<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.2 s after click at 234,648">

16. 👁 watched, 2.1 s after click at 234,648<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 234,648">

17. 👁 watched, 3.1 s after click at 234,648<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 234,648">

18. 👁 watched, 4.1 s after click at 234,648<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.1 s after click at 234,648">

19. 👁 watched, 5.2 s after click at 234,648<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 5.2 s after click at 234,648">

**The screen it ended on**, after: click at 234,648

<img src="final.png" width="512" alt="a new install is not asked: the final screen">
