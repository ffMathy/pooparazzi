# Diapers · cancel logs nothing

✅ **Holds.** After Pee was ticked and Cancel tapped, Home showed no diaper row; the tree lists only Last fed, Today, Feed, Diaper and Start sleep. Tapping Diaper reopened the "Diaper" sheet at once at 11:19 AM with the Pee and Poop checkboxes both unticked. Home also shows a "Couldn't save · Tap to retry" banner, which this scenario doesn't cover.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancel logs nothing
Given the Diaper sheet opened now, Pee ticked
When the parent taps Cancel
Then the sheet closes, Home shows no diaper row, and Diaper opens the sheet again at once with nothing ticked
```

**Test data**

- deleted the diaper change an earlier scenario left in History, so Home started with no diaper row

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 204,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 204,27">

3. after: click at 160,298<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,298">

4. after: click at 263,59<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 263,59">

5. after: click at 26,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 26,26">

6. after: click at 233,552<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,552">

7. after: click at 87,565<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 87,565">

8. after: click at 265,441<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 265,441">

**The screen it ended on**, after: click at 233,552

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
