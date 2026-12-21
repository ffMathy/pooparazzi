# Welcome · continuing without an account

❌ **Does not hold.** After "New: US" (tried twice, waiting about 25 s in all), the phone's close-up stays black and the screen reader only reads "(a fresh install: the app starts again)". The app never opened, so the Welcome and its "Continue without an account" button never showed and the scenario could not be performed.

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

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

**The screen it ended on**, after: wait 10 s

<img src="final.png" width="512" alt="continuing without an account: the final screen">
