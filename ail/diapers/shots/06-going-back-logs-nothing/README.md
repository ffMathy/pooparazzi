# Diapers · going back logs nothing

✅ **Holds.** After pressing Back with the Diaper sheet open and Pee ticked, the sheet closed and Home is shown with no diaper row: only "Last fed" / "No feeds yet", Today reads 0 pee and 0 poop, and the screen reader list has no last-diaper entry.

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

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 87,575<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,575">

**The screen it ended on**, after: click at 53,712

<img src="final.png" width="512" alt="going back logs nothing: the final screen">
