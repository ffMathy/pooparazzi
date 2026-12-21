# RemoveBaby · cancelling keeps the baby

❌ **Does not hold.** The phone app never shows a screen: after "New: US" (tapped twice, about 45 s of waiting in all, where a fresh install should take about 10 s) the phone's close-up stays black. TalkBack reads only "(a fresh install: the app starts again)". So Settings with Noa and Ida and the "Remove Ida?" dialog can't be reached, and Cancel can't be tapped.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancelling keeps the baby
Given the "Remove Ida?" dialog
When the parent taps Cancel
Then the section still lists Noa and Ida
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

<img src="final.png" width="512" alt="cancelling keeps the baby: the final screen">
