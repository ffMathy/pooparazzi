# EditFeed · tapping the picked type clears it

✅ **Holds.** After tapping the picked Bottle in the edit sheet and tapping Save, History for Yesterday (Sat 19 Dec) lists the row "Feed" at 11:00 AM. The screen reader reads it as "Feed, 11:00 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the picked type clears it
Given the edit sheet of a Bottle feed yesterday at 11:00 AM
When the parent taps Bottle and then Save
Then yesterday lists "Feed" at 11:00 AM
```

**Test data**

- a Bottle feed logged yesterday (Sat 19 Dec) at 11:00 AM through the test panel's 'bottle 1d 11:00' log on a fresh US install

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 204,26<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 204,26">

4. after: click at 36,78<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 36,78">

5. after: click at 159,298<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,298">

6. after: click at 159,156<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,156">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="tapping the picked type clears it: the final screen">
