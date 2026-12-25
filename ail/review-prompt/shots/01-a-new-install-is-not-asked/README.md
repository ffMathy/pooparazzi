# ReviewPrompt · a new install is not asked

✅ **Holds.** On a new install with its first run skipped and a sleep started and ended (Today shows "&lt;1m sleep", and the button is back to "Start sleep"), Home stayed idle for more than 5 s, well past the 1.5 s delay. No "Enjoying Pooparazzi?" dialog showed on any watched screen or on the screen now, and the TalkBack list has only Home's own items.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install is not asked
Given a new install, its first run skipped, with a sleep started and ended
When Home is idle
Then no "Enjoying Pooparazzi?" shows
```

**Test data**

- a new US install with its first run skipped ("Your baby" and the Welcome intro)
- one sleep started at 10:39 AM and ended within a minute (&lt;1m)

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 288,23<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 288,23">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,429">

6. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,429">

7. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 160,429">

8. 👁 watched, click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 288,23">

9. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 288,23">

10. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.2 s after click at 288,23">

11. 👁 watched, click at 160,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 160,641">

12. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 160,641">

13. 👁 watched, click at 159,422<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 159,422">

14. 👁 watched, 1.1 s after click at 159,422<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,422">

15. 👁 watched, click at 234,648<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 234,648">

16. 👁 watched, 1.1 s after click at 234,648<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 234,648">

17. 👁 watched, click at 160,641<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 160,641">

18. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 160,641">

19. 👁 watched, click at 234,648<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 234,648">

20. 👁 watched, 1.1 s after click at 234,648<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 234,648">

21. 👁 watched, 2.1 s after click at 234,648<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 234,648">

22. 👁 watched, 3.1 s after click at 234,648<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.1 s after click at 234,648">

23. 👁 watched, 4.1 s after click at 234,648<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 4.1 s after click at 234,648">

24. 👁 watched, 5.1 s after click at 234,648<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 5.1 s after click at 234,648">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a new install is not asked: the final screen">
