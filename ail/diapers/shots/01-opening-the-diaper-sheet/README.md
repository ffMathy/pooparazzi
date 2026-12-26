# Diapers · opening the Diaper sheet

✅ **Holds.** Tapping Diaper on Home with nothing logged ("No feeds yet") opened the sheet "Diaper" over the time 3:18 PM, with Cancel. It offers −15m, −10m, −5m and +5m; +5m is dimmed and the screen reader list says "5 minutes later · button, disabled", while the other three are plain buttons. Pee and Poop both show empty boxes and read "not checked", and Save is at the bottom.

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

- nothing typed or made beyond what the steps below show

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: wait 3 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 3 s">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: scroll down at 600,120<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 600,120">

8. after: scroll up at 600,120<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll up at 600,120">

**The screen it ended on**, after: scroll down at 600,120

<img src="final.png" width="512" alt="opening the Diaper sheet: the final screen">
