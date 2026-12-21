# SignIn · the account screen signed out

❌ **Does not hold.** After pressing "New: US" twice and waiting about 27 seconds in all, the phone still shows nothing. The phone area and the close-up are both black. The screen reader pane only reads "(a fresh install: the app starts again)". The Welcome never appeared, so "Continue without an account" could not be chosen and Settings › Account could not be reached.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the account screen signed out
Given a build with a backup, nobody signed in, the Welcome answered with "Continue without an account"
When the parent opens Settings › Account, whose row reads "Not signed in" and "Your log is only on this phone. Sign in to back it up."
Then it reads "Without an account, everything you log is saved only on this phone and your watch. If the phone is lost or reset, the log is lost with it." and "You can create an account at any time in Settings. Everything logged until then is backed up as soon as you do, and you can share it with your family."
And it offers "Continue with Google", then "or use email" with an Email field and "Email me a sign-in link", and "By continuing you agree to the privacy policy."
And there is no password field, no "Forgot password?" and no "Create account"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 8 s

<img src="final.png" width="512" alt="the account screen signed out: the final screen">
