# TypicalDay · a typical day needs three logged days

✅ **Holds.** With a pee diaper logged at 09:00 yesterday (Fri 25 Dec) and two days ago (Thu 24 Dec), Statistics shows the Typical day card, under "Last 30 days", reading "A typical day shows once 3 days in this range are logged.", with no plot or rows.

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
- a pee diaper yesterday, Fri 25 Dec, at 09:00
- a pee diaper two days ago, Thu 24 Dec, at 09:00

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “pee 1d 09:00; pee 2d 09:00” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “pee 1d 09:00; pee 2d 09:00” at 630,496">

3. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.7 s after click at 359,712">

4. 👁 watched, wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, wait 1.5 s">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

**The screen it ended on**, after: scroll down at 160,500

<img src="final.png" width="512" alt="a typical day needs three logged days: the final screen">
