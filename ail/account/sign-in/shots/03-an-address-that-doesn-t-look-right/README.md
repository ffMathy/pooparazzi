# SignIn · an address that doesn't look right

✅ **Holds.** With "parent" in the Email field, one tap on "Email me a sign-in link" shows "Enter a valid email address" under the field. The screen stays on the form and never changes to "Check your email". The phone's Mail listed only two emails, both to parent@example.com, matching the earlier scenario's send and send again, and none to "parent", so no email was sent.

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
- the Email field filled with the invalid address "parent" on the signed-out Account screen

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “parent” at 150,330<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “parent” at 150,330">

3. after: click at 26,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 26,27">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 150,124<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 150,124">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: type “parent” at 150,330<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “parent” at 150,330">

8. 👁 watched, 1.1 s after click at 160,386<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,386">

9. 👁 watched, 2.1 s after click at 160,386<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 160,386">

10. 👁 watched, click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 160,712">

11. after: click at 160,386<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,386">

12. after: click at 136,390<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 136,390">

13. after: click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,712">

**The screen it ended on**, after: click at 72,390

<img src="final.png" width="512" alt="an address that doesn't look right: the final screen">
