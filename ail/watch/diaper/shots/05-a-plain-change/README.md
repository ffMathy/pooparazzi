# WatchDiaper · a plain change

✅ **Holds.** After Save with nothing ticked, Logged read "Diaper at 1:53 AM", the time of the Diaper tap (watched screens 1 to 5). Once Logged closed, the Diaper row reads "just now" with the clock still at 1:53, and it is spoken "Diaper. Last diaper, diaper, just now, at 1:53 AM".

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

- an earlier diaper logged at 1:52 AM
- a plain diaper change logged from the watch at 1:53 AM, with neither Pee nor Poop ticked

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several">

3. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,376">

4. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,376">

5. 👁 watched, click at 227,500<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 227,500">

6. 👁 watched, 1.1 s after click at 227,500<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,500">

7. 👁 watched, 2.1 s after click at 227,500<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 227,500">

8. 👁 watched, 3.1 s after click at 227,500<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 227,500">

9. 👁 watched, 4.1 s after click at 227,500<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 4.1 s after click at 227,500">

10. 👁 watched, 5.1 s after click at 227,500<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 5.1 s after click at 227,500">

11. 👁 watched, 6.1 s after click at 227,500<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 6.1 s after click at 227,500">

12. 👁 watched, 7.1 s after click at 227,500<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 7.1 s after click at 227,500">

13. 👁 watched, 8.1 s after click at 227,500<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 8.1 s after click at 227,500">

**The screen it ended on**, after: click at 227,376

<img src="final.png" width="512" alt="a plain change: the final screen">
