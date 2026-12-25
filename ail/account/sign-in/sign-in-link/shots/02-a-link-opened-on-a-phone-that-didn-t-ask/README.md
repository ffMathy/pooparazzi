# SignInLink · a link opened on a phone that didn't ask for it

✅ **Holds.** On a new install showing the Welcome, opening the link another phone asked for showed the card "To finish signing in, enter the email address the link was sent to." with the Email field and "Sign in". After typing parent@example.com and tapping "Sign in", the screen now asks "Back up to Google Firebase?" and says "You're signed in as parent@example.com. Nothing has been uploaded yet."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a link opened on a phone that didn't ask for it
Given a new install showing the Welcome, and a sign-in link to parent@example.com that another phone asked for
When the parent opens the link on this phone
Then the card asks "To finish signing in, enter the email address the link was sent to.", with the Email field and "Sign in"
When the parent types "parent@example.com" and taps "Sign in"
Then the consent asks "Back up to Google Firebase?" for parent@example.com
```

**Test data**

- typed “parent@example.com”
- a new install (US region, build with backup) showing the Welcome
- a sign-in link to parent@example.com asked for by another phone, from the Mail screen

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,712">

4. after: click at 136,390<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 136,390">

5. after: click at 159,247<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,247">

6. after: click at 159,118<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,118">

7. after: type “parent@example.com” at 159,548<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “parent@example.com” at 159,548">

8. 👁 watched, 1.1 s after click at 159,602<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,602">

9. 👁 watched, 2.1 s after click at 159,602<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 159,602">

10. 👁 watched, 3.1 s after click at 159,602<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 159,602">

11. 👁 watched, 4.1 s after click at 159,602<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.1 s after click at 159,602">

**The screen it ended on**, after: click at 159,602

<img src="final.png" width="512" alt="a link opened on a phone that didn't ask for it: the final screen">
