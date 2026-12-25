# Welcome · continuing without an account

✅ **Holds.** Tapping "Continue without an account" on the Welcome led to Your baby, whose hint read "Names and birth dates stay on this phone and your watch." After the rest of the first run Home appeared, and Settings › Account now reads "Not signed in" ("Your log is only on this phone. Sign in to back it up.").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: continuing without an account
Given the Welcome
When the parent taps "Continue without an account"
Then Your baby follows, its hint reading "Names and birth dates stay on this phone and your watch."
And after the first run, Home, with Settings › Account reading "Not signed in"
```

**Test data**

- a new US install of the build with a backup, nobody signed in, no baby name or birth date entered (Your baby skipped with "Skip for now", intro tour skipped)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,298<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,298">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="continuing without an account: the final screen">
