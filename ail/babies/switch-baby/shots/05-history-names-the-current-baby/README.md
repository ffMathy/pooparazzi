# SwitchBaby · history names the current baby

✅ **Holds.** After tapping History on Home with Ida as the current baby (the Switch baby sheet listed Noa and Ida, with Ida chosen), the History screen opened and shows "Ida" directly under the title "History"; the screen reader list also reads "History" and "Ida".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: history names the current baby
Given two babies, "Noa" and "Ida", with Ida the current baby
When the parent opens History
Then "Ida" shows under the title "History"
```

**Test data**

- two babies, Noa and Ida, with Ida the current baby
- a running sleep for Ida since 4:53 PM, already there and shown in her History

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 37,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 37,27">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

**The screen it ended on**, after: click at 204,27

<img src="final.png" width="512" alt="history names the current baby: the final screen">
