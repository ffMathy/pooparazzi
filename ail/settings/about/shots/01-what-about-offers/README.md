# About · what about offers

✅ **Holds.** On a new install (New: US), with onboarding skipped and Settings scrolled to About, About reads "Pooparazzi" over "Version 0.1.0". Below it, in this order, are the rows "Introduction" ("How to use Pooparazzi, step by step"), "Privacy policy" ("What is stored, where, and your rights"), "Download my data" ("The whole log and the babies' names as a ZIP file"), "Import data" ("Merge a downloaded ZIP file into the log") and "Font licences" ("Google Sans Flex and Atkinson Hyperlegible Next, SIL Open Font License 1.1").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what about offers
Given Settings on a new install
Then About reads "Pooparazzi" and "Version 0.1.0"
And its rows read "Introduction" ("How to use Pooparazzi, step by step"), "Privacy policy" ("What is stored, where, and your rights"), "Download my data" ("The whole log and the babies' names as a ZIP file"), "Import data" ("Merge a downloaded ZIP file into the log") and "Font licences" ("Google Sans Flex and Atkinson Hyperlegible Next, SIL Open Font License 1.1"), in that order
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 289,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,26">

6. after: scroll down at 160,500<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 160,500">

**The screen it ended on**, after: scroll down at 160,500

<img src="final.png" width="512" alt="what about offers: the final screen">
