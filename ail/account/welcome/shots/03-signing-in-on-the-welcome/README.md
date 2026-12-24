# Welcome · signing in on the welcome

✅ **Holds.** After tapping "Email me a sign-in link" the second card read "Check your email"; opening the link from the email showed the consent "Back up to Google Firebase?"; after "I agree" the "Your baby" screen followed, its hint reading "Names and birth dates are shared with your family and kept in your backup."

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

- typed “parent@example.com”
- a new US install of the build with a backup, nobody signed in
- an account for parent@example.com, signed in through the emailed link on the Firebase emulators

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: type “parent@example.com” at 159,588<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “parent@example.com” at 159,588">

4. after: click at 159,643<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,643">

5. after: wait 2 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 2 s">

6. after: click at 136,390<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 136,390">

7. after: click at 159,118<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,118">

**The screen it ended on**, after: click at 159,554

<img src="final.png" width="512" alt="signing in on the welcome: the final screen">
