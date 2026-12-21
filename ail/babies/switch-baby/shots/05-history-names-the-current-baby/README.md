# SwitchBaby · history names the current baby

✅ **Holds.** History is open with the title "History" and "Ida" directly under it (TalkBack reads "History" then "Ida"). Ida was the current baby: the Switch baby sheet showed Noa and Ida with Ida chosen, and it was cancelled first.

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

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 36,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 36,26">

3. after: click at 264,547<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 264,547">

**The screen it ended on**, after: click at 204,26

<img src="final.png" width="512" alt="history names the current baby: the final screen">
