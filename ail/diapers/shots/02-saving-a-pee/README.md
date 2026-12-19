# Diapers · saving a pee

✅ **Holds.** After Save the Diaper sheet closed and no receipt appeared in any of the watched screens. Home's diaper row reads "Pee" over "just now · 8:23 PM" (spoken "Last diaper, pee, just now, at 8:23 PM"). Today reads 0 feeds, 1 pee, 0 poop. The "Couldn't save · Tap to retry" in the top bar is the test phone's (no Play services), as the harness note says, not the app's.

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

- one diaper change logged at 8:23 PM with Pee ticked

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 87,566<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 87,566">

3. 👁 watched, 0.7 s after click at 233,647<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.7 s after click at 233,647">

4. 👁 watched, 1.2 s after click at 233,647<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.2 s after click at 233,647">

5. 👁 watched, 1.7 s after click at 233,647<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.7 s after click at 233,647">

6. 👁 watched, 2.2 s after click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.2 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="saving a pee: the final screen">
