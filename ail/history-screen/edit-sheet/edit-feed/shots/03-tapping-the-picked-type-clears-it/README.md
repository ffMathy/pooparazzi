# EditFeed · tapping the picked type clears it

✅ **Holds.** After tapping the picked Bottle and then Save, the sheet closed. Yesterday (Sun 20 Dec) in History lists a row "Feed" at "11:00 AM" with no type, and the summary reads 1 feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the picked type clears it
Given the edit sheet of a Bottle feed yesterday at 11:00 AM
When the parent taps Bottle and then Save
Then yesterday lists "Feed" at 11:00 AM
```

**Test data**

- a Bottle feed logged yesterday (Sun 20 Dec) at 11:00 AM, with the harness log 'bottle 1d 11:00' on a new US install

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 204,26<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 204,26">

4. after: click at 36,78<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 36,78">

5. after: click at 159,297<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,297">

6. after: click at 159,157<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,157">

7. after: click at 233,615<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,615">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="tapping the picked type clears it: the final screen">
