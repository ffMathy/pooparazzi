# ReviewPrompt · a new install is not asked

✅ **Holds.** On a new install with its first run skipped, I started a sleep and ended it with Woke up (the app's sheet called this very short sleep "Sleep cancelled"). Home then stayed idle for over 6 s with no sheet and nothing running: it shows "Start sleep", Feed and Diaper. No "Enjoying Pooparazzi?" dialog appeared on any watched screen or on the screen now, and the screen reader list has no such text.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install is not asked
Given a new install, its first run skipped, with a sleep started and ended
When Home is idle
Then no "Enjoying Pooparazzi?" shows
```

**Test data**

- a new US install with its first run skipped
- one sleep of under a minute, started with Start sleep and ended with Woke up

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 288,23<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 288,23">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,429">

7. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 160,429">

8. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 160,429">

9. 👁 watched, click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 288,23">

10. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.2 s after click at 288,23">

11. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.2 s after click at 288,23">

12. 👁 watched, click at 160,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 160,641">

13. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 160,641">

14. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 160,641">

15. 👁 watched, click at 159,422<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 159,422">

16. 👁 watched, 1.1 s after click at 159,422<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,422">

17. 👁 watched, click at 234,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 234,647">

18. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 234,647">

19. 👁 watched, click at 160,641<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 160,641">

20. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 160,641">

21. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 160,641">

22. 👁 watched, click at 234,647<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 234,647">

23. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 234,647">

24. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 234,647">

25. 👁 watched, 3.1 s after click at 234,647<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.1 s after click at 234,647">

26. 👁 watched, 4.1 s after click at 234,647<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 4.1 s after click at 234,647">

27. 👁 watched, 5.1 s after click at 234,647<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 5.1 s after click at 234,647">

28. 👁 watched, 6.2 s after click at 234,647<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 6.2 s after click at 234,647">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a new install is not asked: the final screen">
