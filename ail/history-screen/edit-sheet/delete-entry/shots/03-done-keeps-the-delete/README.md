# DeleteEntry · Done keeps the delete

✅ **Holds.** After tapping Done on the "Feed deleted" receipt, the receipt sheet is gone and Home shows in full; the Lamp still reads "Last fed – No feeds yet" (the screen reader also reads "Last fed, No feeds yet") and Today shows 0 feeds.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Done keeps the delete
Given a feed deleted from the Lamp's edit sheet
When the parent taps Done on its receipt
Then the receipt closes and the Lamp still reads "No feeds yet"
```

**Test data**

- a feed logged 15 minutes ago with just the time (Wed 23 Dec 19:59), deleted from the Lamp's edit sheet

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,184<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,184">

3. after: click at 263,59<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 263,59">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="Done keeps the delete: the final screen">
