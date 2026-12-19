# DeleteEntry · Done keeps the delete

✅ **Holds.** After tapping Done on the "Feed deleted" receipt, the receipt sheet is gone and Home shows the Lamp reading "Last fed" with "No feeds yet". Today shows 0 feeds, so the delete was kept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Done keeps the delete
Given a feed deleted from the Lamp's edit sheet
When the parent taps Done on its receipt
Then the receipt closes and the Lamp still reads "No feeds yet"
```

**Test data**

- the one feed logged today, deleted from the Lamp's edit sheet

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 161,175<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 161,175">

3. after: click at 264,62<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 264,62">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="Done keeps the delete: the final screen">
