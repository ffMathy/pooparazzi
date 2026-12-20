# WakeUp · a sleep ended within a minute is cancelled

✅ **Holds.** After tapping Woke up a few seconds after the sleep started (receipt closed with Done first), the receipt reads "Sleep cancelled" over "Slept &lt;1m", with Undo and Done. It has no nudges and no Edit; Done stands alone in the last row. The screen reader lists the sleep button as "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a sleep ended within a minute is cancelled
Given a sleep started a few seconds ago, its receipt closed with Done
When the parent taps Woke up
Then the receipt reads "Sleep cancelled" over "Slept <1m", with Undo and Done
And it offers no nudges and no Edit
And the sleep button reads "Start sleep"
```

**Test data**

- a sleep started at 2:13 AM, its receipt closed with Done, then ended with Woke up within the minute

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,641">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 263,539<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 263,539">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. after: click at 233,648<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,648">

7. after: click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,641">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="a sleep ended within a minute is cancelled: the final screen">
