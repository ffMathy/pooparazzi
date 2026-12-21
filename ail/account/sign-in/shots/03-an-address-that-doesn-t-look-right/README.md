# SignIn · an address that doesn't look right

❌ **Does not hold.** After a fresh install (New: US twice, then New: UK), the phone screen stays blank for over 20 s each time. TalkBack only ever reads "(a fresh install: the app starts again)". The app never shows the Welcome or any screen, so I could not reach Settings › Account to type "parent" and tap "Email me a sign-in link". Earlier the app was stuck on the baby step, where "Skip for now" and "Continue" did nothing when clicked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an address that doesn't look right
Given the Account screen signed out
When the parent types "parent" and taps "Email me a sign-in link"
Then it says "Enter a valid email address", and no email is sent
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 439,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 439,712">

**The screen it ended on**, after: wait 5 s

<img src="final.png" width="512" alt="an address that doesn't look right: the final screen">
