# WatchDiaper · a plain change

✅ **Holds.** After Save with nothing ticked, Logged read "Diaper at 1:34 AM", the time of the Diaper tap. Once Logged closed, the Diaper row reads "just now" with the clock still at 1:34, and it is spoken "Diaper. Last diaper, diaper, just now, at 1:34 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a plain change
Given Diaper, opened just now
When the parent taps Save with nothing ticked
Then Logged reads "Diaper at" the time of the Diaper tap
And once Logged has closed, the Diaper row reads how long since the change in clock minutes ("just now" within its minute), spoken "Diaper. Last diaper, diaper," that duration ", at" that time
```

**Test data**

- a plain diaper change logged on the watch at 1:34 AM, with neither Pee nor Poop ticked

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,376">

3. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,376">

4. 👁 watched, click at 227,496<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,496">

5. 👁 watched, 0.6 s after click at 227,496<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,496">

6. 👁 watched, 1.1 s after click at 227,496<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,496">

7. 👁 watched, 1.6 s after click at 227,496<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 227,496">

8. 👁 watched, 2.1 s after click at 227,496<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 227,496">

9. 👁 watched, 2.6 s after click at 227,496<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 227,496">

10. 👁 watched, 3.1 s after click at 227,496<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 227,496">

11. 👁 watched, 3.6 s after click at 227,496<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.6 s after click at 227,496">

12. 👁 watched, 4.1 s after click at 227,496<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.1 s after click at 227,496">

13. 👁 watched, 4.6 s after click at 227,496<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 4.6 s after click at 227,496">

14. 👁 watched, 5.1 s after click at 227,496<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 5.1 s after click at 227,496">

15. 👁 watched, 5.6 s after click at 227,496<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 5.6 s after click at 227,496">

16. 👁 watched, 6.1 s after click at 227,496<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 6.1 s after click at 227,496">

17. 👁 watched, 6.6 s after click at 227,496<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 6.6 s after click at 227,496">

18. 👁 watched, 7.1 s after click at 227,496<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 7.1 s after click at 227,496">

19. 👁 watched, 7.6 s after click at 227,496<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 7.6 s after click at 227,496">

20. 👁 watched, 8.1 s after click at 227,496<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 8.1 s after click at 227,496">

**The screen it ended on**, after: click at 227,376

<img src="final.png" width="512" alt="a plain change: the final screen">
