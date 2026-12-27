# LogWidget · after waking the sleep button says how long the baby is awake

✅ **Holds.** After tapping Woke up on the 4×2 widget (358 × 208), its sleep button reads "Start sleep" over "&lt;1m" at 9:45 PM, the same minute as the wake-up (the receipt says "Woke up at 9:45 PM"), and the screen reader list reads it as "Start sleep, Awake &lt;1m · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: after waking the sleep button says how long the baby is awake
Given a 4×2 widget, and a sleep that has just ended on the widget
Then the sleep button reads "Start sleep" over the clock minutes since the wake-up ("<1m" within its minute), spoken "Start sleep, Awake" and that duration
```

**Test data**

- a sleep that had been running for 16 minutes, ended with Woke up on the 4×2 widget at 9:45 PM

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="after waking the sleep button says how long the baby is awake: the final screen">
