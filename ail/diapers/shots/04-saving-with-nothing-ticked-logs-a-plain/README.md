# Diapers · saving with nothing ticked logs a plain change

✅ **Holds.** After tapping Save with nothing ticked, Home's diaper row reads "Diaper" over "just now · 5:33 AM", the change's time, and Today counts 0 pee and 0 poop.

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

- a fresh US install with baby setup and the welcome tour skipped, nothing logged
- a plain diaper change at 5:33 AM, saved with neither Pee nor Poop ticked

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 233,553<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,553">

8. 👁 watched, 1.1 s after click at 234,648<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 234,648">

9. 👁 watched, 2.1 s after click at 234,648<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 234,648">

10. 👁 watched, 3.1 s after click at 234,648<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 234,648">

**The screen it ended on**, after: click at 234,648

<img src="final.png" width="512" alt="saving with nothing ticked logs a plain change: the final screen">
