# HomeLamp · tapping the Lamp while asleep opens the running sleep

❌ **Does not hold.** The app never rendered: the only window (untitled, 1024 × 768 at 0,0) stayed entirely black after about 11 s of waiting and a click. There is no Lamp to tap and no "Edit sheet" to open, so the Given (a sleep started 20 minutes ago) could not be set up.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Lamp while asleep opens the running sleep
Given a sleep that started 20 minutes ago
When the parent taps the Lamp
Then "Edit sleep" opens with Fell asleep at the sleep's start, and Woke up reading "Still asleep" with "End now"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 1010,760

<img src="final.png" width="512" alt="tapping the Lamp while asleep opens the running sleep: the final screen">
