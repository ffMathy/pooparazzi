# Diapers · opening the Diaper sheet

✅ **Holds.** After tapping Diaper on Home (which showed 'No feeds yet' and 'Today: 0 feeds, 0 pee, 0 poop'), a sheet opened titled "Diaper" over "11:15 AM" (pane "Diaper · 11:15 AM", the time it was tapped), with a Cancel button. It offers the nudges −15m, −10m, −5m and +5m, and +5m is disabled ("5 minutes later · button, disabled"). The Pee and Poop tiles have empty checkboxes (both unticked), and the Save button is there.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: opening the Diaper sheet
Given the baby is awake on Home with nothing logged
When the parent taps Diaper
Then the sheet "Diaper" opens over the time now, with Cancel
And it offers the nudges −15m, −10m, −5m and +5m, of which +5m can't be tapped
And Pee and Poop, both unticked, and Save
```

**Test data**

- deleted the two feeds an earlier scenario had logged, through History, so Home had nothing logged

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 264,322<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 264,322">

3. after: click at 204,26<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 204,26">

4. after: click at 160,298<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,298">

5. after: click at 262,59<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 262,59">

6. after: click at 160,298<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,298">

7. after: click at 262,59<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 262,59">

8. after: click at 26,26<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 26,26">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="opening the Diaper sheet: the final screen">
