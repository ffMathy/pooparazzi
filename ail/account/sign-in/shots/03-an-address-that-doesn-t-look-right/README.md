# SignIn · an address that doesn't look right

✅ **Holds.** After typing "parent" and tapping "Email me a sign-in link" once, the Account screen says "Enter a valid email address" under the Email field and stays on the form (no "Check your email"). The Mail app, checked after the tap, held only two emails, both to parent@example.com, matching the earlier scenario's send and send again, and none to "parent".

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

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “parent” at 150,330<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “parent” at 150,330">

3. after: press Control+A<br>
   <img src="step-03.png" width="512" alt="step 3: after: press Control+A">

4. after: click at 26,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 26,27">

5. after: click at 158,124<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 158,124">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: type “parent” at 150,331<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “parent” at 150,331">

8. after: click at 159,386<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,386">

9. after: click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,712">

10. after: click at 136,395<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 136,395">

11. after: click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,712">

**The screen it ended on**, after: click at 72,395

<img src="final.png" width="512" alt="an address that doesn't look right: the final screen">
