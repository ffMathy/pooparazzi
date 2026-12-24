# About · what about offers

✅ **Holds.** In Settings on a fresh install, About reads "Pooparazzi" and "Version 0.1.0", followed in order by "Introduction" ("How to use Pooparazzi, step by step"), "Privacy policy" ("What is stored, where, and your rights"), "Download my data" ("The whole log and the babies' names as a ZIP file"), "Import data" ("Merge a downloaded ZIP file into the log") and "Font licences" ("Google Sans Flex and Atkinson Hyperlegible Next, SIL Open Font License 1.1").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what about offers
Given Settings on a new install
Then About reads "Pooparazzi" and "Version 0.1.0"
And its rows read "Introduction" ("How to use Pooparazzi, step by step"), "Privacy policy" ("What is stored, where, and your rights"), "Download my data" ("The whole log and the babies' names as a ZIP file"), "Import data" ("Merge a downloaded ZIP file into the log") and "Font licences" ("Google Sans Flex and Atkinson Hyperlegible Next, SIL Open Font License 1.1"), in that order
```

**Test data**

- a new install in the US region, with the baby setup and the introduction skipped and nothing logged

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,429">

6. 👁 watched, click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 288,23">

7. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.2 s after click at 288,23">

8. 👁 watched, click at 289,27<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 289,27">

9. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 289,27">

10. 👁 watched, scroll down at 160,500<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, scroll down at 160,500">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="what about offers: the final screen">
