# Appearance · a new install follows auto

✅ **Holds.** On a new install with the first run skipped, Settings shows Appearance with three segments, Auto, Night and Day. Auto is chosen (filled, with a check) and the other two are not. Under it is the hint "Auto uses Night in the evening and at night, while a sleep runs, and when the phone is in dark theme."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install follows auto
Given a new install, its first run skipped
When the parent opens Settings
Then Appearance offers Auto, Night and Day, with Auto chosen
And under it "Auto uses Night in the evening and at night, while a sleep runs, and when the phone is in dark theme."
```

**Test data**

- a new install (New: US) with the baby step and the welcome intro skipped

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 289,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,26">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a new install follows auto: the final screen">
