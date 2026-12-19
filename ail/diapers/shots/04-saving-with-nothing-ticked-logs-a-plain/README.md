# Diapers · saving with nothing ticked logs a plain change

✅ **Holds.** After tapping Save on the Diaper sheet with nothing ticked, Home's diaper row reads "Diaper" over "just now · 11:18 AM" (spoken "Last diaper, just now, at 11:18 AM"). Today reads 0 pee and 0 poop. To get there, the earlier scenario's 11:07 Pee + poop entry was deleted in History, which left only the plain 11:18 change. A "Couldn't save · Tap to retry" banner is also up; this scenario says nothing about it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving with nothing ticked logs a plain change
Given the Diaper sheet opened now
When the parent taps Save
Then Home's diaper row reads "Diaper" over the clock minutes since the change ("just now" within its minute) and the change's time
And Today counts 0 pee and 0 poop
```

**Test data**

- a plain diaper change at 11:18 AM, saved with nothing ticked
- deleted the 11:07 AM Pee + poop entry an earlier scenario had logged, so Today counts only this change

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 233,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 233,553">

3. after: click at 233,647<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 233,647">

4. after: click at 204,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 204,26">

5. after: click at 159,346<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,346">

6. after: click at 264,59<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 264,59">

**The screen it ended on**, after: click at 26,26

<img src="final.png" width="512" alt="saving with nothing ticked logs a plain change: the final screen">
