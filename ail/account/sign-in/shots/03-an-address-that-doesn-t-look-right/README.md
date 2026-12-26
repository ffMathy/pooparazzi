# SignIn · an address that doesn't look right

✅ **Holds.** After typing "parent" and tapping "Email me a sign-in link" once, the Account screen says "Enter a valid email address" under the Email field and stays on the form, with no "Check your email". The phone's Mail listed only two emails, both to parent@example.com from an earlier scenario, and none to "parent", so no email was sent.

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

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “parent” at 158,330<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “parent” at 158,330">

3. after: click at 26,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 26,27">

4. after: click at 158,124<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 158,124">

5. after: type “parent” at 158,330<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “parent” at 158,330">

6. after: click at 158,386<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 158,386">

7. after: click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,712">

8. after: click at 136,390<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 136,390">

9. after: click at 54,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 54,712">

**The screen it ended on**, after: click at 72,390

<img src="final.png" width="512" alt="an address that doesn't look right: the final screen">
