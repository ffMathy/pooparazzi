# WakeUp · a sleep ended within a minute is cancelled

✅ **Holds.** Tapping Woke up a few seconds after starting a sleep (whose receipt was closed with Done) brought up a receipt titled "Sleep cancelled" over "Slept &lt;1m". It has Undo and Done, and Done stands alone in the last row, with no −15m/−10m/−5m/+5m nudges and no Edit. The screen reader lists the sleep button behind the sheet as "Start sleep · Awake since 4:55 AM".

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

- a sleep started and, a few seconds later, ended with Woke up (after an earlier 20-minute sleep that ended at 4:55 AM)

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,641">

3. after: click at 233,648<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 233,648">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a sleep ended within a minute is cancelled: the final screen">
