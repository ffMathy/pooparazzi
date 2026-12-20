# Introduction · skipping the introduction

✅ **Holds.** After tapping Skip on the introduction's third page ("Feeds and diapers"), Home shows. It has the baby's name, "Last fed" with "No feeds yet", the Today summary, and the Feed, Diaper and Start sleep buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: skipping the introduction
Given the first run's introduction on its third page
When the parent taps Skip
Then Home shows
```

**Test data**

- a fresh US install whose Your baby step was skipped

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 159,605<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,605">

5. after: click at 159,605<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,605">

**The screen it ended on**, after: click at 288,22

<img src="final.png" width="512" alt="skipping the introduction: the final screen">
