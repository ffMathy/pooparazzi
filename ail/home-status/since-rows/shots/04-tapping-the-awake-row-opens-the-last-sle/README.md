# SinceRows · tapping the Awake row opens the last sleep

✅ **Holds.** Tapping the Awake row opened "Edit sleep" with Fell asleep Today 4:18 AM (the sleep's start, logged as 04:18) and Woke up Today 4:38 AM (the time it was ended with Woke up and Done); Duration reads 20m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Awake row opens the last sleep
Given a sleep that started 20 minutes ago, ended with Woke up and Done
When the parent taps the Awake row
Then "Edit sleep" opens with Fell asleep at the sleep's start and Woke up at its end
```

**Test data**

- a sleep started 20 minutes ago (Sat 26 Dec 4:18 AM), ended with Woke up and Done at 4:38 AM

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 234,647<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 234,647">

**The screen it ended on**, after: click at 159,311

<img src="final.png" width="512" alt="tapping the Awake row opens the last sleep: the final screen">
