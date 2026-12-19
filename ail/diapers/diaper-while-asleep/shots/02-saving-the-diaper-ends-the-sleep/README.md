# DiaperWhileAsleep · saving the diaper ends the sleep

✅ **Holds.** After Save, Home shows "Awake" with "&lt;1m · 8:37 PM", which is the change's time. The sleep button reads "Start sleep". The diaper row reads "Pee" with "just now · 8:37 PM". Today counts "20m" of sleep, from 8:17 to 8:37 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving the diaper ends the sleep
Given the Diaper sheet of a sleep that started 20 minutes ago, Pee ticked
When the parent taps Save
Then the sleep has ended at the change's time: Home reads "Awake" since then, and the sleep button "Start sleep"
And Home's diaper row reads "Pee", and Today counts the sleep from its start to the change in clock minutes ("20m", or "21m" when the minute turned between the start and the change)
```

**Test data**

- a sleep started and backdated to 8:17 PM (20 minutes before the change)
- a diaper change at 8:37 PM with Pee ticked

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. after: click at 53,592<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 53,592">

7. after: click at 196,592<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 196,592">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

9. after: click at 233,553<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 233,553">

10. after: click at 87,566<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 87,566">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="saving the diaper ends the sleep: the final screen">
