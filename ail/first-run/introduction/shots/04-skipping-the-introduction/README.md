# Introduction · skipping the introduction

✅ **Holds.** After tapping Skip once on the first run's introduction, on its third page ("Feeds and diapers"), Home shows: the "Baby" header with History, Statistics and Settings, "Last fed – No feeds yet", the Today summary, and the Feed, Diaper and Start sleep buttons. The introduction is no longer on screen.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: skipping the introduction
Given the first run's introduction on its third page
When the parent taps Skip
Then Home shows
```

**Test data**

- a new US install with no logs, its first-run introduction stepped to page 3 with Next tapped twice

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,605<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,605">

3. after: click at 159,605<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,605">

**The screen it ended on**, after: click at 288,23

<img src="final.png" width="512" alt="skipping the introduction: the final screen">
