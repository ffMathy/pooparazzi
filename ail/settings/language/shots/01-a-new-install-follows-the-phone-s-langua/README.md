# Language · a new install follows the phone's language

✅ **Holds.** After a fresh 'New: US' install (English) with the first run skipped, opening Settings shows the Language section with three rows: "System default" (radio filled), "English" and "Dansk". The screen reader also reads "System default · selected · radiobutton".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install follows the phone's language
Given a new install on a phone set to English, its first run skipped
When the parent opens Settings
Then Language offers "System default", "English" and "Dansk", with "System default" chosen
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

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: click at 289,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 289,27">

**The screen it ended on**, after: scroll down at 160,500

<img src="final.png" width="512" alt="a new install follows the phone's language: the final screen">
