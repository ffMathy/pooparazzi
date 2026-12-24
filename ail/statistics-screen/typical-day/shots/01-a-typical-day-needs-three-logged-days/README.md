# TypicalDay · a typical day needs three logged days

✅ **Holds.** With only two pees logged (Tue 22 Dec 09:00 and Wed 23 Dec 09:00, now Thu 24 Dec), the Typical day card on Statistics reads "A typical day shows once 3 days in this range are logged.", exactly as the scenario states.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a typical day needs three logged days
Given a pee diaper at 9:00 AM yesterday and two days ago
When the parent opens Statistics
Then the Typical day card reads "A typical day shows once 3 days in this range are logged."
```

**Test data**

- typed “pee 2d 09:00; pee 1d 09:00”
- a pee diaper at 9:00 AM two days ago (Tue 22 Dec)
- a pee diaper at 9:00 AM yesterday (Wed 23 Dec)

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “pee 2d 09:00; pee 1d 09:00” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “pee 2d 09:00; pee 1d 09:00” at 630,496">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “pee 2d 09:00; pee 1d 09:00” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “pee 2d 09:00; pee 1d 09:00” at 630,496">

5. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.7 s after click at 359,712">

6. 👁 watched, click at 247,27<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 247,27">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

**The screen it ended on**, after: scroll down at 160,500

<img src="final.png" width="512" alt="a typical day needs three logged days: the final screen">
