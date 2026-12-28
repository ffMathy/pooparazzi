# StartSleep · done keeps the sleep running

✅ **Holds.** After tapping Done the receipt is closed (Home shows with no sheet or scrim over it) and the sleep button still reads "Woke up"; the Lamp reads "Asleep", 1 m, since 4:51 PM, so the sleep keeps running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: done keeps the sleep running
Given the receipt of a sleep started now
When the parent taps Done
Then the receipt closes
And the sleep button still reads "Woke up"
```

**Test data**

- a sleep started now (4:51 PM) by tapping Start sleep on Home, after undoing the sleep left by an earlier scenario

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 264,540<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 264,540">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

**The screen it ended on**, after: click at 234,648

<img src="final.png" width="512" alt="done keeps the sleep running: the final screen">
