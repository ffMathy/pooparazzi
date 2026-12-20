# Diapers · opening the Diaper sheet

✅ **Holds.** After tapping Diaper on an empty Home ("No feeds yet", Today: 0 feeds, 0 pee, 0 poop), a sheet opens. It is titled "Diaper" over "5:51 AM", the time it was opened, with Cancel beside the title. It shows −15m, −10m and −5m as buttons and +5m dimmed, which the tree reads as "button, disabled". Below are the Pee and Poop tiles, both "not checked", and Save at the bottom end.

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

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: wait 10 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 10 s">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,22">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="opening the Diaper sheet: the final screen">
