# Diapers · opening the Diaper sheet

✅ **Holds.** After tapping Diaper on Home with nothing logged ("No feeds yet"), the sheet "Diaper" is open over 8:31 PM, the time it was tapped, with Cancel. It shows −15m, −10m, −5m and a dimmed +5m, which the screen reader list gives as "5 minutes later · button, disabled". Pee and Poop both have empty boxes and read "not checked", and Save is shown as a button.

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

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: wait 2 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 2 s">

4. after: click at 233,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 233,553">

5. after: drag from 160,546 to 160,250<br>
   <img src="step-05.png" width="512" alt="step 5: after: drag from 160,546 to 160,250">

6. after: scroll down at 600,130<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 600,130">

7. after: scroll up at 600,130<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll up at 600,130">

**The screen it ended on**, after: scroll down at 600,130

<img src="final.png" width="512" alt="opening the Diaper sheet: the final screen">
