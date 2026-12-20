# StartSleep · done keeps the sleep running

✅ **Holds.** After tapping Done the receipt sheet is gone and Home shows with no sheet over it. The sleep button reads "Woke up", and the Lamp reads "Asleep" "just now" since 2:09 AM, so the sleep is still running.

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

- a sleep started at 2:09 AM by tapping Start sleep (after undoing the sleep an earlier scenario left)

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 263,539<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 263,539">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="done keeps the sleep running: the final screen">
