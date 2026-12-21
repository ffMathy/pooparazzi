# BackupConsent · agreeing starts the backup

❌ **Does not hold.** After "New: US" (clicked twice, about 45 s of waiting in all), the app never opened: the phone area and the close-up stay black, and the screen reader only reads "(a fresh install: the app starts again)". No Welcome appeared, so I couldn't sign in as parent@example.com, reach the consent screen or tap "I agree".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: agreeing starts the backup
Given the consent screen on a new install, signed in on the Welcome as "parent@example.com"
When the parent taps "I agree"
Then the backend holds a family for parent@example.com, and after the first run Settings › Family lists "parent@example.com" with "You · Started the family"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 10 s

<img src="final.png" width="512" alt="agreeing starts the backup: the final screen">
