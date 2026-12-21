# Welcome · signing in on the welcome

❌ **Does not hold.** I pressed "New: US" twice and waited each time (about 21 s after the first, 33 s after the second, where the harness says about 10 s). The phone's close-up stayed blank, and the screen reader still reads only "(a fresh install: the app starts again)". The app never showed the Welcome ("No account needed"), so the sign-in steps could not be done.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: signing in on the welcome
Given the Welcome
When the parent types "parent@example.com", taps "Email me a sign-in link" and opens the link in the email
Then the second card reads "Check your email" until the link is opened, and then the consent asks "Back up to Google Firebase?"
And after "I agree", Your baby follows, its hint reading "Names and birth dates are shared with your family and kept in your backup."
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 15 s

<img src="final.png" width="512" alt="signing in on the welcome: the final screen">
