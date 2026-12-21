# Language · choosing dansk

✅ **Holds.** After tapping Dansk (with "System default" chosen before), the Dansk row's radio is now filled and System default and English are empty. The screen-reader list also reads "Dansk · selected · radiobutton". The choice showed after a short wait, not right after the tap.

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

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,500<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,500">

3. after: click at 159,405<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,405">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="choosing dansk: the final screen">
