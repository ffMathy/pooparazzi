# Diapers · cancel logs nothing

✅ **Holds.** After I ticked Pee and tapped Cancel, the sheet closed and nothing was logged. Home behind the sheet shows only "Last fed · No feeds yet" and "Today: 0 feeds, 0 pee, 0 poop", with no diaper row. Tapping Diaper opened the sheet "Diaper · 00:26" again at once, with Pee and Poop both "not checked".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancel logs nothing
Given the Diaper sheet opened now, Pee ticked
When the parent taps Cancel
Then the sheet closes, Home shows no diaper row, and Diaper opens the sheet again at once with nothing ticked
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 439,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 439,712">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 87,565<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,565">

7. after: click at 264,441<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 264,441">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
