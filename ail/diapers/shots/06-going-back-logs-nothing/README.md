# Diapers · going back logs nothing

✅ **Holds.** With the Diaper sheet open and Pee ticked, one Back closed the sheet. Home now shows only "Last fed – No feeds yet", Today with 0 feeds, 0 pee and 0 poop, and the Feed, Diaper and Start sleep buttons. There is no diaper row, and the screen reader list goes from "Last fed, No feeds yet" straight to "Today: 0 feeds, 0 pee, 0 poop".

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

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 87,566<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 87,566">

**The screen it ended on**, after: click at 53,712

<img src="final.png" width="512" alt="going back logs nothing: the final screen">
