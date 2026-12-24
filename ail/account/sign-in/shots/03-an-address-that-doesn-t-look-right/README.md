# SignIn · an address that doesn't look right

✅ **Holds.** After typing "parent" and tapping "Email me a sign-in link" once, the Account screen says "Enter a valid email address" under the Email field and stays on the form, with no "Check your email". The phone's Mail, opened after the tap, showed no email to "parent": it held only two emails to parent@example.com, an address not typed in this run and apparently left from the earlier sign-in link scenario.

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
- a fresh US install with a backup, Welcome answered with "Continue without an account", nobody signed in
- the invalid address "parent" typed in the Email field

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 159,337<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,337">

4. after: click at 159,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 289,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 289,27">

7. after: click at 150,124<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 150,124">

8. after: type “parent” at 159,331<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “parent” at 159,331">

9. after: click at 159,386<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,386">

10. after: click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,712">

11. after: click at 166,390<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 166,390">

12. after: click at 160,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,712">

**The screen it ended on**, after: click at 102,390

<img src="final.png" width="512" alt="an address that doesn't look right: the final screen">
