# StartSleep · done keeps the sleep running

✅ **Holds.** After tapping Done the receipt sheet is gone and Home shows again. The sleep button still reads "Woke up", and the Lamp reads "Asleep" "just now" since 9:49 PM, so the sleep keeps running.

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

- a sleep started at 9:49 PM with Start sleep, after undoing the earlier nudged sleep

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 918,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 918,712">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="done keeps the sleep running: the final screen">
