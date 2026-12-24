# EditFeed · moving a feed's time

✅ **Holds.** After one tap on +5m, Time in the edit sheet read 11:05 AM and "was 11:00 AM". After Save the sheet closed, and Yesterday · Wed 23 Dec lists a single "Bottle" at 11:05 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a feed's time
Given the edit sheet of a Bottle feed yesterday at 11:00 AM
When the parent taps +5m under Time
Then Time reads 11:05 AM and "was 11:00 AM", and Save lists "Bottle" at 11:05 AM
```

**Test data**

- a Bottle feed logged yesterday (Wed 23 Dec) at 11:00 AM, moved to 11:05 AM

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.7 s after click at 359,712">

3. 👁 watched, click at 204,27<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 204,27">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 36,79<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 36,79">

6. after: click at 159,298<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,298">

7. after: click at 266,315<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 266,315">

8. 👁 watched, 0.6 s after click at 234,615<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 234,615">

9. 👁 watched, 1.1 s after click at 234,615<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 234,615">

10. 👁 watched, 1.6 s after click at 234,615<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 234,615">

11. 👁 watched, 2.1 s after click at 234,615<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 234,615">

**The screen it ended on**, after: click at 234,615

<img src="final.png" width="512" alt="moving a feed's time: the final screen">
