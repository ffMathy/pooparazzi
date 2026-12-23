# WakeUp · undoing a cancelled sleep

✅ **Holds.** After tapping Undo on the "Sleep cancelled" receipt, the receipt closed and Home shows the sleep running again: the Lamp reads "Asleep", "just now", since 4:38 PM (the sleep's start), and the sleep button reads "Woke up" (screen reader: "Woke up, end sleep · Asleep since 4:38 PM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a cancelled sleep
Given a sleep that was just cancelled
When the parent taps Undo on its receipt
Then the sleep runs again from its start, and the sleep button reads "Woke up"
```

**Test data**

- a sleep started at 4:38 PM and ended within a minute with Woke up, so it was cancelled (receipt "Sleep cancelled", "Slept &lt;1m")

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="undoing a cancelled sleep: the final screen">
