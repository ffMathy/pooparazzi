# AddBaby · adding a baby with a birth date

✅ **Holds.** After picking today (Dec 25, 2026) in the date picker, then OK and Add, Settings shows a second baby under "Babies" whose pill reads "Born Dec 25, 2026", which is today's date. Noa's pill still reads "Add birth date".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: adding a baby with a birth date
Given the Add a baby dialog
When the parent taps "Add birth date", picks today, taps OK and then Add
Then the new baby's pill in Settings reads "Born" and today's date
```

**Test data**

- typed “Noa”
- a first baby named "Noa", made in onboarding, with no birth date
- a second, unnamed baby with the birth date Dec 25, 2026 (today)

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: type “Noa” at 159,151<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “Noa” at 159,151">

4. after: click at 159,376<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,376">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 289,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 289,27">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 73,317<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 73,317">

9. after: click at 87,139<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 87,139">

10. after: click at 238,321<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 238,321">

11. after: click at 278,438<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 278,438">

**The screen it ended on**, after: click at 275,289

<img src="final.png" width="512" alt="adding a baby with a birth date: the final screen">
