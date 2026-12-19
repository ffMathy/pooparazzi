# SinceRows · tapping the Awake row opens the last sleep

❌ **Does not hold.** The app never drew anything. The only window, a full-screen untitled one at 0,0 (1024 × 768), stayed completely black through waits of about 10 s and a hover over its middle. Home, the Awake row and 'Edit sleep' never appeared, so the Given couldn't be set up and the When couldn't be done.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Awake row opens the last sleep
Given a sleep that started 20 minutes ago, ended with Woke up and Done
When the parent taps the Awake row
Then "Edit sleep" opens with Fell asleep at the sleep's start and Woke up at its end
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: hover over at 512,384

<img src="final.png" width="512" alt="tapping the Awake row opens the last sleep: the final screen">
