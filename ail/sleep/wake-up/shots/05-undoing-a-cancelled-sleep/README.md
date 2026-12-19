# WakeUp · undoing a cancelled sleep

✅ **Holds.** After Undo on the "Sleep cancelled" receipt, the notice shows "Undone". The Lamp reads "Asleep" since 10:39 PM, the cancelled sleep's original start, so the sleep runs again from its start. The sleep button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a cancelled sleep
Given a sleep that was just cancelled
When the parent taps Undo on its receipt
Then the sleep runs again from its start, and the sleep button reads "Woke up"
```

**Test data**

- a fresh US install, onboarding skipped, with a sleep started at 10:39 PM, its receipt closed with Done, then ended with Woke up within a minute so it was cancelled

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,22">

6. after: click at 160,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,641">

7. after: click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,647">

8. after: click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,641">

**The screen it ended on**, after: click at 263,589

<img src="final.png" width="512" alt="undoing a cancelled sleep: the final screen">
