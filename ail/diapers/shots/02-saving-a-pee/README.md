# Diapers · saving a pee

✅ **Holds.** After ticking Pee and tapping Save, the Diaper sheet closed and no receipt appeared on any screen watched for 3.2 s or on the screen now. Home's diaper row reads "Pee" over "just now · 2:46 AM", and Today counts 1 pee and 0 poop.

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

- a pee diaper change logged at 2:46 AM through the Diaper sheet

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 87,566<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 87,566">

3. 👁 watched, 0.7 s after click at 234,648<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.7 s after click at 234,648">

4. 👁 watched, 1.1 s after click at 234,648<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 234,648">

5. 👁 watched, 1.6 s after click at 234,648<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 234,648">

6. 👁 watched, 2.2 s after click at 234,648<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.2 s after click at 234,648">

7. 👁 watched, 2.7 s after click at 234,648<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.7 s after click at 234,648">

8. 👁 watched, 3.2 s after click at 234,648<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.2 s after click at 234,648">

**The screen it ended on**, after: click at 234,648

<img src="final.png" width="512" alt="saving a pee: the final screen">
