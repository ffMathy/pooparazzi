# StartSleep · done keeps the sleep running

✅ **Holds.** After tapping Done, the receipt sheet is gone: no sheet on screen, and the screen reader list now shows only Home's controls. The sleep is still running: the sleep button reads "Woke up" and the Lamp reads "Asleep" since 11:47 AM.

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

- a sleep started at 11:47 AM via Start sleep, left running after Done

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 266,540<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 266,540">

3. after: click at 175,711<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 175,711">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: click at 234,647<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 234,647">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="done keeps the sleep running: the final screen">
