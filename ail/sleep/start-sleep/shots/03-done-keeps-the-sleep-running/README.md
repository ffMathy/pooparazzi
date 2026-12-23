# StartSleep · done keeps the sleep running

✅ **Holds.** After tapping Done once, the "Sleep started" receipt is closed and Home is fully shown with no sheet or scrim. The sleep button still reads "Woke up" (screen reader: "Woke up, end sleep · Asleep since 12:28 PM"), and the Lamp reads "Asleep", "just now", 12:28 PM, so the sleep is still running.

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

- a fresh US install with no earlier logs, onboarding skipped
- a sleep started now (12:28 PM) by tapping Start sleep on Home

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

6. after: click at 159,378<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,378">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="done keeps the sleep running: the final screen">
