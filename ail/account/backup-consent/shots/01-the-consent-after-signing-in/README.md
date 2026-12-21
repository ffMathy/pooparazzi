# BackupConsent · the consent after signing in

❌ **Does not hold.** The app never showed its Welcome, so the Given can't be set up. After 'New: US' (twice) and 'New: UK' (over 17 s of waiting each time), the phone screen and the close-up stay black. TalkBack reads only "(a fresh install: the app starts again)". No 'Back up to Google Firebase?' screen could be reached.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the consent after signing in
Given a new install that has just signed in on the Welcome as "parent@example.com", not agreed on this phone
Then a full screen asks "Back up to Google Firebase?" with "You're signed in as parent@example.com. Nothing has been uploaded yet. Before anything is, please agree to this:"
And it says what is uploaded, who sees it, where, and how to change one's mind, then "Details are in the privacy policy."
And it offers "I agree" and "Not now, sign out"
And nothing is in the backend yet
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. 👁 watched, 3.1 s after click at 439,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 439,712">

4. 👁 watched, 6.1 s after click at 439,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 439,712">

5. 👁 watched, wait 8 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, wait 8 s">

**The screen it ended on**, after: click at 439,712

<img src="final.png" width="512" alt="the consent after signing in: the final screen">
