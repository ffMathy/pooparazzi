# TypicalDay · a typical day needs three logged days

✅ **Holds.** With pee diapers logged at 9:00 yesterday (Thu 24 Dec) and two days ago (Wed 23 Dec), Statistics shows the "Typical day" card ("Last 30 days") reading "A typical day shows once 3 days in this range are logged.", exactly as the scenario says.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a typical day needs three logged days
Given a pee diaper at 9:00 AM yesterday and two days ago
When the parent opens Statistics
Then the Typical day card reads "A typical day shows once 3 days in this range are logged."
```

**Test data**

- typed “pee 1d 09:00; pee 2d 09:00”
- a pee diaper at 9:00 AM yesterday (Thu 24 Dec)
- a pee diaper at 9:00 AM two days ago (Wed 23 Dec)

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “pee 1d 09:00; pee 2d 09:00” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “pee 1d 09:00; pee 2d 09:00” at 630,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “pee 1d 09:00; pee 2d 09:00” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “pee 1d 09:00; pee 2d 09:00” at 630,496">

5. after: click at 358,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 358,712">

6. after: click at 247,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 247,27">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

**The screen it ended on**, after: scroll down at 160,450

<img src="final.png" width="512" alt="a typical day needs three logged days: the final screen">
