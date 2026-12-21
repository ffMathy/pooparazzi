# SinceRows · tapping the Awake row opens the last sleep

✅ **Holds.** Tapping the Awake row opened "Edit sleep" (Today · Mon 21 Dec). Fell asleep reads 6:23 AM, the start of the sleep logged 20 minutes before now (06:43), and Woke up reads 6:43 AM, its end. Duration is 20m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Awake row opens the last sleep
Given a sleep that started 20 minutes ago, ended with Woke up and Done
When the parent taps the Awake row
Then "Edit sleep" opens with Fell asleep at the sleep's start and Woke up at its end
```

**Test data**

- a fresh US install with a sleep from Mon 21 Dec 06:23, ended with Woke up and Done at 06:43

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: click at 233,647<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 233,647">

**The screen it ended on**, after: click at 160,310

<img src="final.png" width="512" alt="tapping the Awake row opens the last sleep: the final screen">
