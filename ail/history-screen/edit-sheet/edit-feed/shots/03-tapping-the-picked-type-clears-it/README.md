# EditFeed · tapping the picked type clears it

✅ **Holds.** After tapping the picked Bottle to clear it and tapping Save, the sheet closed and Yesterday · Thu 24 Dec lists one row, "Feed" at 11:00 AM, no longer "Bottle".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the picked type clears it
Given the edit sheet of a Bottle feed yesterday at 11:00 AM
When the parent taps Bottle and then Save
Then yesterday lists "Feed" at 11:00 AM
```

**Test data**

- a Bottle feed logged yesterday (Thu 24 Dec) at 11:00 AM, on a freshly reset US phone

**Steps** (8)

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

6. after: click at 36,78<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 36,78">

7. after: click at 159,298<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,298">

8. after: click at 160,156<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,156">

**The screen it ended on**, after: click at 234,615

<img src="final.png" width="512" alt="tapping the picked type clears it: the final screen">
