# SinceRows · tapping the Awake row opens the last sleep

✅ **Holds.** Tapping the Awake row opened the "Edit sleep" sheet. It shows Fell asleep 5:29 AM, the sleep's start 20 minutes before 05:49, and Woke up 5:49 AM, its end, with Duration 20m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Awake row opens the last sleep
Given a sleep that started 20 minutes ago, ended with Woke up and Done
When the parent taps the Awake row
Then "Edit sleep" opens with Fell asleep at the sleep's start and Woke up at its end
```

**Test data**

- a sleep from 5:29 AM to 5:49 AM on Sun 20 Dec, ended with Woke up and Done

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 160,310

<img src="final.png" width="512" alt="tapping the Awake row opens the last sleep: the final screen">
