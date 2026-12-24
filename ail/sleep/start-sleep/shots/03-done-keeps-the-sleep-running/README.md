# StartSleep · done keeps the sleep running

✅ **Holds.** After one tap on Done, the "Sleep started" receipt closed: Home shows with no sheet or scrim, and the screen reader lists only Home's items. The sleep button still reads "Woke up" (spoken "Woke up, end sleep · Asleep since 9:55 AM"), and the Lamp reads "Asleep", "just now", 9:55 AM.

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

- a freshly installed app (New: US) with onboarding skipped and no earlier logs
- a sleep started at 9:55 AM by tapping Start sleep on Home, still running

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
