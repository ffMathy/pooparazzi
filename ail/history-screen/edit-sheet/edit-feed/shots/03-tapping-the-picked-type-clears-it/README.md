# EditFeed · tapping the picked type clears it

✅ **Holds.** After tapping the picked Bottle to clear it and tapping Save, the edit sheet closed. Yesterday's list shows one row, "Feed" at 11:00 AM, and TalkBack reads "Feed, 11:00 AM · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the picked type clears it
Given the edit sheet of a Bottle feed yesterday at 11:00 AM
When the parent taps Bottle and then Save
Then yesterday lists "Feed" at 11:00 AM
```

**Test data**

- the feed yesterday at 11:00 AM, made a Bottle feed through its edit sheet (Bottle picked, then Save) before the scenario

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,297<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,297">

3. after: click at 159,156<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,156">

4. after: click at 233,615<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 233,615">

5. after: click at 159,297<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,297">

6. after: click at 159,156<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,156">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="tapping the picked type clears it: the final screen">
