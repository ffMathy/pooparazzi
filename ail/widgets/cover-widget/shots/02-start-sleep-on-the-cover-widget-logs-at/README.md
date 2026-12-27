# CoverWidget · Start sleep on the cover widget logs at once

✅ **Holds.** After one tap on Start sleep, the 352 × 339 cover screen widget reads "Sleep started at 10:03 PM", matching the phone's clock (10:03 PM), with Undo beside it, and its sleep button now reads "Woke up" (&lt;1m).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Start sleep on the cover widget logs at once
Given a cover-screen widget at 352 × 339, with the baby awake
When the parent taps its Start sleep
Then it reads "Sleep started at" the time now, with Undo, and its sleep button "Woke up"
```

**Test data**

- a feed logged 3 h before the phone's start time (Sun 27 Dec 19:01), with no sleep running, so the baby was awake

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 159,608

<img src="final.png" width="512" alt="Start sleep on the cover widget logs at once: the final screen">
