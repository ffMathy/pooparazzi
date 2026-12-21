# StartSleep · edit opens the sleep

✅ **Holds.** After tapping Edit the receipt is gone and the "Edit sleep" sheet is open. Fell asleep reads 5:47 AM, the time now: the Lamp says asleep less than a minute, since 5:47 AM. Woke up reads "Still asleep" with End now.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: edit opens the sleep
Given the receipt of a sleep started now
When the parent taps Edit
Then the receipt closes and "Edit sleep" opens, with Fell asleep at the time now and Woke up reading "Still asleep"
```

**Test data**

- a sleep started at 5:47 AM today (Mon 21 Dec) with Start sleep, still running

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,641">

3. after: click at 62,686<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 62,686">

**The screen it ended on**, after: click at 62,647

<img src="final.png" width="512" alt="edit opens the sleep: the final screen">
