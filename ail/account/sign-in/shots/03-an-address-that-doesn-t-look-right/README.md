# SignIn · an address that doesn't look right

✅ **Holds.** After typing "parent" and tapping "Email me a sign-in link", the Account screen says "Enter a valid email address" under the Email field and stays on the form, with no "Check your email". Mail, opened after the tap, showed no email to "parent": only two to parent@example.com, which match the two sends of the earlier sign-in link scenario.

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
- a fresh US install with backup on, Welcome answered with "Continue without an account", baby step and intro tour skipped
- the address "parent" typed in the Email field

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 159,337<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 159,337">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 159,429<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,429">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 289,26<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 289,26">

8. after: click at 159,124<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,124">

9. after: type “parent” at 159,331<br>
   <img src="step-09.png" width="512" alt="step 9: after: type “parent” at 159,331">

10. 👁 watched, 0.6 s after click at 159,386<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 159,386">

11. 👁 watched, 1.1 s after click at 159,386<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 159,386">

12. 👁 watched, 1.6 s after click at 159,386<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 159,386">

13. 👁 watched, 2.1 s after click at 159,386<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 159,386">

14. after: click at 159,386<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,386">

15. after: click at 160,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 160,712">

16. after: click at 165,390<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 165,390">

17. after: click at 160,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 160,712">

**The screen it ended on**, after: click at 102,390

<img src="final.png" width="512" alt="an address that doesn't look right: the final screen">
