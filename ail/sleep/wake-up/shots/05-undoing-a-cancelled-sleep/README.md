# WakeUp · undoing a cancelled sleep

✅ **Holds.** After tapping Undo on the "Sleep cancelled" receipt, the notice reads "Undone". The Lamp reads "Asleep", 1 m, since 7:56 PM, which is the start of the cancelled sleep. The sleep button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a cancelled sleep
Given a sleep that was just cancelled
When the parent taps Undo on its receipt
Then the sleep runs again from its start, and the sleep button reads "Woke up"
```

**Test data**

- a sleep started at 7:56 PM and ended with Woke up within a minute, so it was cancelled

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 233,647<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 233,647">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

4. after: click at 233,647<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 233,647">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

**The screen it ended on**, after: click at 263,589

<img src="final.png" width="512" alt="undoing a cancelled sleep: the final screen">
