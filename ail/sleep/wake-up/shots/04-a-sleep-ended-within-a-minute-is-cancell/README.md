# WakeUp · a sleep ended within a minute is cancelled

✅ **Holds.** After tapping Woke up within a minute of starting the sleep, the receipt reads "Sleep cancelled" over "Slept &lt;1m", with Undo and Done. It shows no nudges and no Edit. The sleep button behind it is read as "Start sleep · Awake since 12:32 PM".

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

- a sleep started at 12:32 PM with the sleep button, its receipt closed with Done, then ended with Woke up within a minute

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,641">

3. after: click at 159,378<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,378">

4. after: click at 234,647<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 234,647">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

**The screen it ended on**, after: scroll down at 500,120

<img src="final.png" width="512" alt="a sleep ended within a minute is cancelled: the final screen">
