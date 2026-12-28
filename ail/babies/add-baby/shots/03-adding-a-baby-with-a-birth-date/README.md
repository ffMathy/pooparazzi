# AddBaby · adding a baby with a birth date

✅ **Holds.** After tapping "Add birth date", picking today (Dec 27, 2026), OK and then Add, Settings shows a new third baby whose pill reads "Born Dec 27, 2026", which is "Born" and today's date. Noa and Ida still show "Add birth date".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: adding a baby with a birth date
Given the Add a baby dialog
When the parent taps "Add birth date", picks today, taps OK and then Add
Then the new baby's pill in Settings reads "Born" and today's date
```

**Test data**

- Two babies already in Settings from earlier scenarios: Noa and Ida, neither with a birth date
- A third, unnamed baby added with birth date Dec 27, 2026 (today)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: click at 73,424<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 73,424">

4. after: click at 87,139<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 87,139">

5. after: click at 41,360<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 41,360">

6. after: click at 278,438<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 278,438">

**The screen it ended on**, after: click at 275,289

<img src="final.png" width="512" alt="adding a baby with a birth date: the final screen">
