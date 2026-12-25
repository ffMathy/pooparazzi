# Welcome · continuing without an account

✅ **Holds.** Tapping "Continue without an account" on the Welcome led to Your baby, with the hint "Names and birth dates stay on this phone and your watch." After the rest of the first run was skipped, Home showed, and Settings › Account now reads "Not signed in" ("Your log is only on this phone. Sign in to back it up.").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: continuing without an account
Given the Welcome
When the parent taps "Continue without an account"
Then Your baby follows, its hint reading "Names and birth dates stay on this phone and your watch."
And after the first run, Home, with Settings › Account reading "Not signed in"
```

**Test data**

- a fresh US install of the build with a backup, nobody signed in, no baby name or birth date entered (Skip for now) and the tour skipped

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 159,337<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 159,337">

4. 👁 watched, 1.1 s after click at 159,337<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 159,337">

5. 👁 watched, 2.1 s after click at 159,337<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 159,337">

6. 👁 watched, click at 159,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 159,429">

7. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 159,429">

8. 👁 watched, click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 288,23">

9. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.2 s after click at 288,23">

10. 👁 watched, click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 289,27">

11. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 289,27">

12. 👁 watched, 2.1 s after click at 289,27<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 289,27">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="continuing without an account: the final screen">
