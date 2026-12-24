# SwitchBaby · history names the current baby

✅ **Holds.** With two babies, Noa and Ida, and Ida the current baby, opening History shows the title "History" with "Ida" directly under it; the screen reader list also reads "Ida".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: history names the current baby
Given two babies, "Noa" and "Ida", with Ida the current baby
When the parent opens History
Then "Ida" shows under the title "History"
```

**Test data**

- two babies, Noa and Ida, with Ida the current baby (left by the earlier scenarios, checked in the Switch baby sheet)
- a running sleep for Ida since 7:12 PM (left by an earlier scenario)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 37,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 37,27">

3. after: click at 265,548<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 265,548">

4. after: click at 204,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 204,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="history names the current baby: the final screen">
