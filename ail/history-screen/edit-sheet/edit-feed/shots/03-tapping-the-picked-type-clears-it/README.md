# EditFeed · tapping the picked type clears it

✅ **Holds.** After tapping the picked Bottle (which cleared the type) and Save, the sheet closed and "Yesterday · Tue 22 Dec" lists a single row reading "Feed" at "11:00 AM", where it was a Bottle feed before.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the picked type clears it
Given the edit sheet of a Bottle feed yesterday at 11:00 AM
When the parent taps Bottle and then Save
Then yesterday lists "Feed" at 11:00 AM
```

**Test data**

- a Bottle feed yesterday (Tue 22 Dec) at 11:00 AM, logged on a freshly installed US phone

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 204,27<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 204,27">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 36,79<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 36,79">

7. after: click at 160,298<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,298">

8. after: click at 160,156<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,156">

9. 👁 watched, 0.6 s after click at 234,615<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 234,615">

10. 👁 watched, 1.1 s after click at 234,615<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 234,615">

11. 👁 watched, 1.6 s after click at 234,615<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 234,615">

12. 👁 watched, 2.1 s after click at 234,615<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 234,615">

**The screen it ended on**, after: click at 234,615

<img src="final.png" width="512" alt="tapping the picked type clears it: the final screen">
