# Diapers · going back logs nothing

✅ **Holds.** After going back with Pee ticked, the Diaper sheet is gone and Home shows only "Last fed / No feeds yet" and Today "0 feeds, 0 pee, 0 poop". There is no diaper row, so nothing was logged.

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

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 264,441<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 264,441">

3. after: click at 233,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 233,553">

4. after: click at 87,565<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 87,565">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="going back logs nothing: the final screen">
