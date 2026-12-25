# WatchLogged · a log within a minute of falling asleep cancels the sleep

✅ **Holds.** After saving a plain diaper less than a minute after the sleep began, Logged read "Diaper at 9:00 PM" (the time now, 9:00 on Main's clock) over "Sleep cancelled too". Once Logged closed by itself, Main's sleep edge button reads "Start sleep" with no state, and the screen reader reads only "Start sleep · button".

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

- a new watch with nothing logged
- a sleep started on the watch a few seconds before the diaper, its Logged left to close
- a plain diaper change logged at 9:00 PM, nothing else chosen

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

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

10. 👁 watched, 0.6 s after click at 227,496<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,496">

11. 👁 watched, 1.1 s after click at 227,496<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,496">

12. 👁 watched, 1.6 s after click at 227,496<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 227,496">

13. 👁 watched, 2.1 s after click at 227,496<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 227,496">

14. 👁 watched, 2.6 s after click at 227,496<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 227,496">

15. 👁 watched, 3.1 s after click at 227,496<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 227,496">

16. 👁 watched, 3.6 s after click at 227,496<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.6 s after click at 227,496">

17. 👁 watched, 4.1 s after click at 227,496<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 4.1 s after click at 227,496">

18. 👁 watched, 4.6 s after click at 227,496<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.6 s after click at 227,496">

19. 👁 watched, 5.1 s after click at 227,496<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 5.1 s after click at 227,496">

20. 👁 watched, 5.6 s after click at 227,496<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.6 s after click at 227,496">

21. 👁 watched, 6.1 s after click at 227,496<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 6.1 s after click at 227,496">

22. 👁 watched, 6.6 s after click at 227,496<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 6.6 s after click at 227,496">

23. 👁 watched, 7.1 s after click at 227,496<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 7.1 s after click at 227,496">

24. 👁 watched, 7.6 s after click at 227,496<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 7.6 s after click at 227,496">

**The screen it ended on**, after: click at 227,496

<img src="final.png" width="512" alt="a log within a minute of falling asleep cancels the sleep: the final screen">
