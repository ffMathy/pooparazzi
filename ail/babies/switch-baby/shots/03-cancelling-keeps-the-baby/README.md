# SwitchBaby · cancelling keeps the baby

❌ **Does not hold.** The app never opened. After two New: US starts, about 40 s of waiting and a tap on the phone, the phone close-up is still black, and TalkBack reads only "(a fresh install: the app starts again)". No Home, top bar or Switch baby sheet ever appeared, so I could not set up the Given (Switch baby sheet with Noa chosen) or tap Cancel.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancelling keeps the baby
Given the Switch baby sheet with Noa chosen
When the parent taps Cancel
Then the sheet closes and the top bar is still spoken "Noa. Switch baby"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,711">

**The screen it ended on**, after: click at 620,395

<img src="final.png" width="512" alt="cancelling keeps the baby: the final screen">
