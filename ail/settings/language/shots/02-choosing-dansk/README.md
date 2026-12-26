# Language · choosing dansk

✅ **Holds.** After tapping Dansk in Settings, where "System default" had been chosen, the Dansk row is highlighted and its radio is filled, while the "System default" and "English" radios are empty.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: choosing dansk
Given Settings with "System default" chosen
When the parent taps Dansk
Then Dansk is chosen
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 159,317

<img src="final.png" width="512" alt="choosing dansk: the final screen">
