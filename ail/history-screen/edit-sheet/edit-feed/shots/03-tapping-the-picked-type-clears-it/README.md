# EditFeed · tapping the picked type clears it

✅ **Holds.** After tapping the picked Bottle (which cleared the type) and then Save, the History page for "Yesterday · Wed 23 Dec" lists one row reading "Feed" at "11:00 AM", with no Bottle type left.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the picked type clears it
Given the edit sheet of a Bottle feed yesterday at 11:00 AM
When the parent taps Bottle and then Save
Then yesterday lists "Feed" at 11:00 AM
```

**Test data**

- a Bottle feed yesterday (Wed 23 Dec) at 11:00 AM, logged on a freshly installed app (US region)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 204,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 204,27">

4. after: click at 36,79<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 36,79">

5. after: click at 159,298<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,298">

6. after: click at 160,156<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,156">

**The screen it ended on**, after: click at 234,615

<img src="final.png" width="512" alt="tapping the picked type clears it: the final screen">
