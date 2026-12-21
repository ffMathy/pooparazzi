# Language · a new install follows the phone's language

✅ **Holds.** After 'New: US' (a fresh install on an English, US phone) and skipping the first run, Settings shows Language with three rows: "System default", "English" and "Dansk". "System default" has the filled radio, and TalkBack reads "System default · selected · radiobutton".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install follows the phone's language
Given a new install on a phone set to English, its first run skipped
When the parent opens Settings
Then Language offers "System default", "English" and "Dansk", with "System default" chosen
```

**Test data**

- a new install on a US (English) phone, first run skipped, no baby added

**Steps** (5)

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

**The screen it ended on**, after: scroll down at 160,500

<img src="final.png" width="512" alt="a new install follows the phone's language: the final screen">
