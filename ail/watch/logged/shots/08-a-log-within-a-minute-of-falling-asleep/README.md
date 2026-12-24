# WatchLogged · a log within a minute of falling asleep cancels the sleep

✅ **Holds.** After a plain diaper was logged within a minute of starting a sleep, Logged read "Diaper at 3:40 AM" (the time now, Main's clock shows 3:40) over "Sleep cancelled too". Once Logged closed by itself, Main's sleep edge button reads "Start sleep" with no state line, and the screen reader reads just "Start sleep · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a log within a minute of falling asleep cancels the sleep
Given a sleep started a few seconds ago, its Logged closed
When the parent logs a plain diaper change
Then Logged reads "Diaper at" the time now over "Sleep cancelled too"
And once Logged has closed, the sleep edge button reads "Start sleep" with no state
```

**Test data**

- a new watch with no logs
- a sleep started on the watch a few seconds before the diaper, its Logged closed by itself
- a plain diaper change logged on the watch at 3:40 AM

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,494">

4. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 227,494">

5. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 227,494">

6. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 227,494">

7. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 5.1 s after click at 227,494">

8. 👁 watched, click at 227,376<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 227,376">

9. after: click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,494">

10. 👁 watched, 1.1 s after click at 227,496<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,496">

11. 👁 watched, 2.1 s after click at 227,496<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 227,496">

12. 👁 watched, 3.1 s after click at 227,496<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 227,496">

13. 👁 watched, 4.1 s after click at 227,496<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 4.1 s after click at 227,496">

14. 👁 watched, 5.1 s after click at 227,496<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 5.1 s after click at 227,496">

15. 👁 watched, 6.1 s after click at 227,496<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 6.1 s after click at 227,496">

16. 👁 watched, 7.1 s after click at 227,496<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 7.1 s after click at 227,496">

17. 👁 watched, 8.1 s after click at 227,496<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 8.1 s after click at 227,496">

**The screen it ended on**, after: click at 227,496

<img src="final.png" width="512" alt="a log within a minute of falling asleep cancels the sleep: the final screen">
