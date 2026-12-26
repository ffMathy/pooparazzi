# FirstRun · skipping both ends on Home

✅ **Holds.** After "Skip for now" on Your baby and Skip on the introduction, Home shows with its top bar reading "Baby" (unnamed). Last fed shows "–" and "No feeds yet"; Today shows 0 feeds, 0 pee, 0 poop and "&lt;1m" sleep, with the button still offering "Start sleep", so no entry appears as logged.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: skipping both ends on Home
Given a new install on Your baby
When the parent taps "Skip for now" and then Skip on the introduction
Then Home shows with the baby unnamed, its top bar reading "Baby"
And nothing is logged: Last fed reads "No feeds yet"
```

**Test data**

- a new US install with an empty Logs box: nothing logged, baby unnamed

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,498">

3. 👁 watched, 3.1 s after click at 358,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 358,712">

4. 👁 watched, 6.1 s after click at 358,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 358,712">

5. 👁 watched, click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,429">

6. after: click at 358,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 358,712">

**The screen it ended on**, after: click at 288,23

<img src="final.png" width="512" alt="skipping both ends on Home: the final screen">
