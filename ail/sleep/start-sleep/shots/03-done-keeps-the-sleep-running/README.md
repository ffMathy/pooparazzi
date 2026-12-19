# StartSleep · done keeps the sleep running

✅ **Holds.** After tapping Done the receipt bottom sheet has closed and Home shows again. The sleep button still reads "Woke up", and the Lamp reads "Asleep" "just now" since 1:13 PM, so the sleep keeps running.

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

- a sleep started at 1:13 PM on a freshly installed app (US), with onboarding skipped

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 383,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 383,711">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="done keeps the sleep running: the final screen">
