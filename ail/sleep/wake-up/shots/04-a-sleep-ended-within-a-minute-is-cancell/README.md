# WakeUp · a sleep ended within a minute is cancelled

✅ **Holds.** After tapping Woke up within a minute of starting, the receipt reads "Sleep cancelled" over "Slept &lt;1m", with Undo and Done. It has no nudge chips and no Edit, and Done stands alone in its row. The screen reader lists the sleep button as "Start sleep · Awake since 11:50 AM · button", so the sleep button reads "Start sleep".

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

- a sleep started at about 11:51 AM, its receipt closed with Done, then ended with Woke up a few seconds later

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: click at 233,647<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 233,647">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a sleep ended within a minute is cancelled: the final screen">
