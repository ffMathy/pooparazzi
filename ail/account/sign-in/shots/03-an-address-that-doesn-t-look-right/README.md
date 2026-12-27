# SignIn · an address that doesn't look right

✅ **Holds.** After typing "parent" and tapping "Email me a sign-in link" once, the Account screen says "Enter a valid email address" under the Email field. It did not move to "Check your email", and the phone's Mail listed only the two earlier mails to parent@example.com, none to "parent", so no email was sent.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an address that doesn't look right
Given the Account screen signed out
When the parent types "parent" and taps "Email me a sign-in link"
Then it says "Enter a valid email address", and no email is sent
```

**Test data**

- typed “parent”
- the address "parent" typed in the Email field of the signed-out Account screen
- two sign-in mails to parent@example.com already in Mail, left from the earlier scenario

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “parent” at 150,330<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “parent” at 150,330">

3. after: click at 26,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 26,27">

4. after: click at 158,124<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 158,124">

5. after: type “parent” at 150,330<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “parent” at 150,330">

6. 👁 watched, 1.1 s after click at 159,386<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 159,386">

7. 👁 watched, 2.1 s after click at 159,386<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 159,386">

8. 👁 watched, click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 160,712">

9. after: click at 159,386<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,386">

10. after: click at 136,390<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 136,390">

11. after: click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,712">

**The screen it ended on**, after: click at 72,390

<img src="final.png" width="512" alt="an address that doesn't look right: the final screen">
