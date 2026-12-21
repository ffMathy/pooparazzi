# SwitchBaby · switching to the other baby

❌ **Does not hold.** The app never opened. After three fresh installs (New: US twice, then New: UK), each with 18 to 28 s of waiting, the phone close-up stayed black and the screen reader read only "(a fresh install: the app starts again)". No Home, top bar or Switch baby sheet ever appeared, so the Given (the Switch baby sheet with Noa chosen) could not be set up.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: switching to the other baby
Given the Switch baby sheet with Noa chosen
When the parent taps Ida
Then the sheet closes and the top bar is spoken "Ida. Switch baby"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 439,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 439,712">

**The screen it ended on**, after: wait 10 s

<img src="final.png" width="512" alt="switching to the other baby: the final screen">
