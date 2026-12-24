# TypicalDay · a typical day needs three logged days

✅ **Holds.** With pees logged at 9:00 yesterday (Wed 23 Dec) and two days ago (Tue 22 Dec), Statistics shows the Typical day card reading "A typical day shows once 3 days in this range are logged.", exactly as the scenario says.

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
- a pee diaper yesterday, Wed 23 Dec, at 9:00 AM
- a pee diaper two days ago, Tue 22 Dec, at 9:00 AM

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “pee 1d 09:00; pee 2d 09:00” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “pee 1d 09:00; pee 2d 09:00” at 630,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “pee 1d 09:00; pee 2d 09:00” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “pee 1d 09:00; pee 2d 09:00” at 630,496">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 247,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 247,27">

8. 👁 watched, 1.1 s after click at 247,27<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 247,27">

9. 👁 watched, 2.1 s after click at 247,27<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 247,27">

10. 👁 watched, scroll down at 160,500<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, scroll down at 160,500">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a typical day needs three logged days: the final screen">
