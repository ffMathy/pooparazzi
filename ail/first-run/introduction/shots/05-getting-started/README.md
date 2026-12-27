# Introduction · getting started

✅ **Holds.** After tapping "Get started" once on the last page (6 of 6) of the first run's introduction, Home shows: the "Baby" header with History, Statistics and Settings, "Last fed – No feeds yet", the Today row (0 feeds, 0 pee, 0 poop, &lt;1m sleep), and the Feed, Diaper and Start sleep buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: getting started
Given the first run's introduction on its last page
When the parent taps "Get started"
Then Home shows
```

**Test data**

- a fresh install (New: US) with no logs, Your baby skipped, and the introduction stepped with Next five times to its last page

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 357,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 160,605<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,605">

5. after: click at 160,605<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,605">

6. after: click at 160,605<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,605">

7. after: click at 160,605<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,605">

8. after: click at 160,605<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,605">

**The screen it ended on**, after: click at 160,605

<img src="final.png" width="512" alt="getting started: the final screen">
