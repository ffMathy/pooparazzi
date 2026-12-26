# DeleteEntry · Done keeps the delete

✅ **Holds.** After tapping Done on the "Feed deleted" receipt, the receipt sheet is closed (Home shows Feed, Diaper and Start sleep with no sheet over them) and the Lamp still reads "No feeds yet", with Today at 0 feeds; it stayed so on every watched screen.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Done keeps the delete
Given a feed deleted from the Lamp's edit sheet
When the parent taps Done on its receipt
Then the receipt closes and the Lamp still reads "No feeds yet"
```

**Test data**

- a feed logged 15 minutes ago (Sat 26 Dec 22:38) with Just the time, deleted from the edit sheet opened from the Lamp

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 161,185<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 161,185">

3. after: click at 263,59<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 263,59">

4. 👁 watched, 0.6 s after click at 234,648<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 234,648">

5. 👁 watched, 1.1 s after click at 234,648<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 234,648">

6. 👁 watched, 1.6 s after click at 234,648<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 234,648">

7. 👁 watched, 2.1 s after click at 234,648<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 234,648">

**The screen it ended on**, after: click at 234,648

<img src="final.png" width="512" alt="Done keeps the delete: the final screen">
