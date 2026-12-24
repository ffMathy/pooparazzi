# ReviewPrompt · a new install is not asked

✅ **Holds.** After skipping the first run and starting and ending a sleep, Home was idle ("Start sleep" is back, no sheet open, nothing running). Over 6 s of watching, well past the 1.5 s delay, no "Enjoying Pooparazzi?" dialog showed on the screen or in the screen reader list.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install is not asked
Given a new install, its first run skipped, with a sleep started and ended
When Home is idle
Then no "Enjoying Pooparazzi?" shows
```

**Test data**

- a sleep started at 1:38 PM and ended within a minute (Today shows &lt;1m sleep)

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 288,23">

4. 👁 watched, 2.1 s after click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 288,23">

5. 👁 watched, click at 26,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 26,27">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,641">

9. 👁 watched, click at 159,378<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 159,378">

10. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 159,378">

11. 👁 watched, click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 234,647">

12. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 234,647">

13. 👁 watched, click at 160,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 160,641">

14. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 160,641">

15. 👁 watched, click at 234,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 234,647">

16. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 234,647">

17. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 234,647">

18. 👁 watched, 3.1 s after click at 234,647<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 234,647">

19. 👁 watched, 4.1 s after click at 234,647<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 234,647">

20. 👁 watched, 5.1 s after click at 234,647<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after click at 234,647">

21. 👁 watched, 6.1 s after click at 234,647<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 6.1 s after click at 234,647">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="a new install is not asked: the final screen">
