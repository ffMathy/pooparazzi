# Language · a new install follows the phone's language

✅ **Holds.** On a new US (English) install with the first run skipped, Settings shows a Language section with three radio rows, "System default", "English" and "Dansk"; the radio for "System default" is filled and the other two are empty.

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

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. 👁 watched, 1.1 s after click at 860,308<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 860,308">

5. 👁 watched, 2.1 s after click at 860,308<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 860,308">

6. 👁 watched, scroll down at 160,500<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, scroll down at 160,500">

**The screen it ended on**, after: click at 860,308

<img src="final.png" width="512" alt="a new install follows the phone's language: the final screen">
