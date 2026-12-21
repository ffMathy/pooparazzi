# TypicalDay · a typical day needs three logged days

✅ **Holds.** With a pee logged at 09:00 on Sun 20 Dec (yesterday) and Sat 19 Dec (two days ago), the Statistics screen's Typical day card reads "Last 30 days" and "A typical day shows once 3 days in this range are logged."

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
- a fresh US install with a pee diaper at 9:00 AM on Sun 20 Dec and on Sat 19 Dec (now Mon 21 Dec 18:05)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “pee 1d 09:00; pee 2d 09:00” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “pee 1d 09:00; pee 2d 09:00” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “pee 1d 09:00; pee 2d 09:00” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “pee 1d 09:00; pee 2d 09:00” at 640,527">

5. after: click at 364,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 364,712">

6. after: click at 246,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 246,27">

**The screen it ended on**, after: scroll down at 160,450

<img src="final.png" width="512" alt="a typical day needs three logged days: the final screen">
