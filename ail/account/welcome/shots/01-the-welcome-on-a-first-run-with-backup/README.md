# Welcome · the welcome on a first run with backup

❌ **Does not hold.** The app never showed a screen after a new install. I tried New: US twice and New: UK once, waiting 10–21 s after each. Each time the close-up stayed black and TalkBack read only "(a fresh install: the app starts again)". Neither "No account needed" nor any Welcome card appeared, so the app did not open to its first-run Welcome.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the welcome on a first run with backup
Given a new install of a build with a backup, nobody signed in
When the app opens
Then the screen reads "No account needed" over "Pooparazzi works fully without an account. Choose where your log is kept. You can change your mind later."
And a first card "Only on this phone" says the log is lost with the phone, that cloud backup can be switched on later in Settings › Account, and offers "Continue without an account"
And a second card "Back up to the cloud" offers "Continue with Google", then "or use email" with an Email field and "Email me a sign-in link", and "By continuing you agree to the privacy policy."
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 439,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 439,711">

**The screen it ended on**, after: wait 10 s

<img src="final.png" width="512" alt="the welcome on a first run with backup: the final screen">
