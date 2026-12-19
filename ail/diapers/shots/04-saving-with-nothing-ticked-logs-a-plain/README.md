# Diapers · saving with nothing ticked logs a plain change

✅ **Holds.** After saving the Diaper sheet with nothing ticked, Home's diaper row reads "Diaper" over "1m · 8:27 PM" (it read "just now · 8:27 PM" right after the save). That is the clock minutes since the change and the change's time. Today counts 0 pee and 0 poop. The screen reader reads "Last diaper, 1 minute ago, at 8:27 PM".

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

- one plain diaper change (nothing ticked) at 8:27 PM on a fresh US install

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 233,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,647">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="saving with nothing ticked logs a plain change: the final screen">
