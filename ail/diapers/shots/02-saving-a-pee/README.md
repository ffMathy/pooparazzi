# Diapers · saving a pee

✅ **Holds.** After Save the sheet is gone and, across 2.2 s of watching, no receipt appears. Home's diaper row reads "Pee" over "just now · 2:25 PM", and Today shows 1 pee and 0 poop. The "Couldn't save" icon is the phone's missing Play services, per the panel's note, not a receipt.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving a pee
Given the Diaper sheet opened now
When the parent ticks Pee and taps Save
Then the sheet closes and no receipt follows
And Home's diaper row reads "Pee" over the clock minutes since the change ("just now" within its minute) and the change's time
And Today counts 1 pee and 0 poop
```

**Test data**

- a pee change logged at 2:25 PM, Diaper sheet opened now with only Pee ticked

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 264,441<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 264,441">

3. after: click at 26,26<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 26,26">

4. after: click at 233,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 233,553">

5. after: click at 87,566<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 87,566">

6. 👁 watched, 0.7 s after click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.7 s after click at 233,647">

7. 👁 watched, 1.2 s after click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.2 s after click at 233,647">

8. 👁 watched, 1.7 s after click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.7 s after click at 233,647">

9. 👁 watched, 2.2 s after click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.2 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="saving a pee: the final screen">
