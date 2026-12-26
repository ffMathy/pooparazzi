# Introduction · skipping the introduction

✅ **Holds.** On the first run's introduction, page 3 ("Feeds and diapers"), one tap on Skip closed the introduction and Home shows: "Last fed – No feeds yet", the Today row (0 feeds, 0 pee, 0 poop, &lt;1m sleep) and the Feed, Diaper and Start sleep buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: skipping the introduction
Given the first run's introduction on its third page
When the parent taps Skip
Then Home shows
```

**Test data**

- a fresh US install (New: US) with no logs, Your baby skipped, and the introduction stepped to its third page with Next twice

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 160,605<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,605">

5. after: click at 160,605<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,605">

**The screen it ended on**, after: click at 289,23

<img src="final.png" width="512" alt="skipping the introduction: the final screen">
