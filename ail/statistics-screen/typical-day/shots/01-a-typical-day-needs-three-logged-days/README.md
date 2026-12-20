# TypicalDay · a typical day needs three logged days

✅ **Holds.** After logging pee diapers at 9:00 yesterday (Sat 19 Dec) and two days ago (Fri 18 Dec) and opening Statistics, the Typical day card (Last 30 days) reads "A typical day shows once 3 days in this range are logged." The screen reader reads the same text.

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
- a new US install with a pee diaper at 09:00 on Sat 19 Dec and on Fri 18 Dec (now Sun 20 Dec 06:40)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “pee 1d 09:00; pee 2d 09:00” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “pee 1d 09:00; pee 2d 09:00” at 640,526">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “pee 1d 09:00; pee 2d 09:00” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “pee 1d 09:00; pee 2d 09:00” at 640,526">

5. after: click at 364,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 364,712">

6. after: click at 246,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 246,27">

**The screen it ended on**, after: scroll down at 160,500

<img src="final.png" width="512" alt="a typical day needs three logged days: the final screen">
