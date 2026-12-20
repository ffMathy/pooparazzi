# Diapers · saving with nothing ticked logs a plain change

✅ **Holds.** After tapping Save with nothing ticked, Home's diaper row reads "Diaper" over "just now · 2:41 AM". The screen reader also reads it as "Last diaper, just now, at 2:41 AM". Today shows 0 pee and 0 poop. A "Couldn't save · Tap to retry" item comes from the phone having no Play services, as the harness notes; the scenario doesn't mention it.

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

- a fresh US install, onboarding skipped, with one plain diaper change saved at 2:41 AM with nothing ticked

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="saving with nothing ticked logs a plain change: the final screen">
