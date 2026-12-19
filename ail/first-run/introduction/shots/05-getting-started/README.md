# Introduction · getting started

✅ **Holds.** After tapping "Get started" on the last page of the first run's introduction, Home shows: the baby's name "Noa", the Last fed card, Today's counts, and the Feed, Diaper and Start sleep buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: getting started
Given the first run's introduction on its last page
When the parent taps "Get started"
Then Home shows
```

**Test data**

- a fresh UK install with the baby named Noa, stepped through the introduction to its last page

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 460,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 460,712">

3. after: click at 159,605<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,605">

4. after: click at 159,605<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,605">

5. after: click at 159,605<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,605">

6. after: click at 159,605<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,605">

7. after: click at 159,605<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,605">

**The screen it ended on**, after: click at 159,605

<img src="final.png" width="512" alt="getting started: the final screen">
