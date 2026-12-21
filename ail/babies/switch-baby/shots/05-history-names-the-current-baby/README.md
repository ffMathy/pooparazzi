# SwitchBaby · history names the current baby

❌ **Does not hold.** The app never opened. I clicked New: US twice and waited over 20 s after the first click and 8 s after the second, against the panel's 'about 10 s'. The phone close-up stayed black, and the screen-reader panel still only says '(a fresh install: the app starts again)'. No Home, top bar or History ever appeared, so I could not add two babies or open History.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: history names the current baby
Given two babies, "Noa" and "Ida", with Ida the current baby
When the parent opens History
Then "Ida" shows under the title "History"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 8 s

<img src="final.png" width="512" alt="history names the current baby: the final screen">
