# EditFeed · tapping the picked type clears it

✅ **Holds.** After tapping the picked Bottle (which cleared it) and then Save, the sheet closed and History on "Yesterday · Fri 25 Dec" lists a single row "Feed" at "11:00 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the picked type clears it
Given the edit sheet of a Bottle feed yesterday at 11:00 AM
When the parent taps Bottle and then Save
Then yesterday lists "Feed" at 11:00 AM
```

**Test data**

- a Bottle feed yesterday (Fri 25 Dec) at 11:00 AM, logged with "bottle 1d 11:00" on a new US install

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.2 s after click at 359,712">

3. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.2 s after click at 359,712">

4. 👁 watched, click at 204,26<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 204,26">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 36,78<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 36,78">

7. after: click at 159,298<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,298">

8. after: click at 160,156<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,156">

9. 👁 watched, 0.6 s after click at 233,615<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 233,615">

10. 👁 watched, 1.1 s after click at 233,615<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 233,615">

11. 👁 watched, 1.6 s after click at 233,615<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 233,615">

12. 👁 watched, 2.1 s after click at 233,615<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 233,615">

**The screen it ended on**, after: click at 233,615

<img src="final.png" width="512" alt="tapping the picked type clears it: the final screen">
