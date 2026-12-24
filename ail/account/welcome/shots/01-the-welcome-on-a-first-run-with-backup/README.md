# Welcome · the welcome on a first run with backup

✅ **Holds.** After a fresh install with + backup on, the app opened on the Welcome: "No account needed" over "Pooparazzi works fully without an account. Choose where your log is kept. You can change your mind later." The first card, "Only on this phone", says "If the phone is lost or reset, the log is lost with it." and "You can switch to cloud backup at any time in Settings › Account.", and offers "Continue without an account". The second card, "Back up to the cloud", offers "Continue with Google", then "or use email" with an Email field and "Email me a sign-in link", and ends with "By continuing you agree to the privacy policy."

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

- a new US install of the build with a backup, on emptied Firebase emulators, nobody signed in and nothing logged

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 605,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 605,712">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, scroll down at 160,450<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, scroll down at 160,450">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="the welcome on a first run with backup: the final screen">
