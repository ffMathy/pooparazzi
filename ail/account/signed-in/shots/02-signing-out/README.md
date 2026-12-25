# SignedIn · signing out

✅ **Holds.** After one tap on "Sign out" on the Account screen signed in as parent@example.com, the Account screen was signed out, showing the Email field and "Email me a sign-in link". Back in Settings, the Account row reads "Not signed in" ("Your log is only on this phone. Sign in to back it up.").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: signing out
Given the Account screen signed in as "parent@example.com"
When the parent taps "Sign out"
Then the Account screen is signed out, with the Email field and "Email me a sign-in link"
And Settings › Account's row reads "Not signed in"
```

**Test data**

- an email account signed in as parent@example.com on the build with a backup (Firebase emulators), already signed in when this scenario began

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,229<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,229">

**The screen it ended on**, after: click at 26,27

<img src="final.png" width="512" alt="signing out: the final screen">
