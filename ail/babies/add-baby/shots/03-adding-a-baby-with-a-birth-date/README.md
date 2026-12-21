# AddBaby · adding a baby with a birth date

✅ **Holds.** After adding through the dialog with today's date picked, the new (third) baby's pill in Settings reads "Born Dec 21, 2026", today's date.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: adding a baby with a birth date
Given the Add a baby dialog
When the parent taps "Add birth date", picks today, taps OK and then Add
Then the new baby's pill in Settings reads "Born" and today's date
```

**Test data**

- a third, unnamed baby with birth date Dec 21, 2026, added next to Noa and Ida

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 73,423<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 73,423">

5. after: click at 86,138<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 86,138">

6. after: click at 80,320<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 80,320">

7. after: click at 278,438<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 278,438">

**The screen it ended on**, after: click at 275,289

<img src="final.png" width="512" alt="adding a baby with a birth date: the final screen">
