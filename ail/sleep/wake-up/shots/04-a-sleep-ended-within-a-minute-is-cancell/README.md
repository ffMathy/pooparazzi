# WakeUp · a sleep ended within a minute is cancelled

✅ **Holds.** After tapping Woke up on a sleep a few seconds old, the receipt reads "Sleep cancelled" over "Slept &lt;1m", with Undo and Done (Done alone in the last row). It offers no −15m/−10m/−5m/+5m nudges and no Edit. The screen reader lists the sleep button as "Start sleep · Awake since 5:48 AM". (The "Couldn't save" banner is the harness's missing Play services, not this scenario.)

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

- a sleep started and, after its receipt was closed with Done, ended with Woke up within the same minute

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,641">

3. after: click at 233,647<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 233,647">

4. after: click at 159,641<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,641">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a sleep ended within a minute is cancelled: the final screen">
