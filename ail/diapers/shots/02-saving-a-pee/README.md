# Diapers · saving a pee

✅ **Holds.** After Save the Diaper sheet closed and no receipt appeared in 3 s of watched screens. Home's diaper row reads "Pee" over "just now · 11:15 AM" (spoken "Last diaper, pee, just now, at 11:15 AM"). Today reads 0 feeds, 1 pee, 0 poop. The "Couldn't save · Tap to retry" marker under the title was already there before this scenario's steps.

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

- a pee diaper change logged at 11:15 AM

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 87,565<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 87,565">

3. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 233,647">

4. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 233,647">

5. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 233,647">

6. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 233,647">

7. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.6 s after click at 233,647">

8. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="saving a pee: the final screen">
