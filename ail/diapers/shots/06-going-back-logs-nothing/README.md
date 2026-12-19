# Diapers · going back logs nothing

✅ **Holds.** After pressing Back with Pee ticked on the Diaper sheet, the sheet closed. Home shows only "Last fed" with "No feeds yet" and no diaper row. The screen reader list matches: Last fed, the Today button, Feed, Diaper, Start sleep. Today still counts 0 pee and 0 poop.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back logs nothing
Given the Diaper sheet opened now, Pee ticked
When the parent goes back
Then the sheet closes and Home shows no diaper row
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 87,566<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 87,566">

3. after: click at 175,711<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 175,711">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="going back logs nothing: the final screen">
