# SignIn · an address that doesn't look right

✅ **Holds.** After typing "parent" and tapping "Email me a sign-in link", the signed-out Account screen says "Enter a valid email address" under the Email field and stays on the form, with no "Check your email". The phone's Mail, opened after the tap, listed only two emails, both to parent@example.com from the earlier scenario, and none to "parent", so no email was sent.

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

**Steps** (27)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 159,337<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 159,337">

4. 👁 watched, 1.6 s after click at 159,337<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 159,337">

5. 👁 watched, click at 159,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 159,429">

6. 👁 watched, 1.6 s after click at 159,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 159,429">

7. 👁 watched, click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 288,23">

8. 👁 watched, 1.6 s after click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 288,23">

9. 👁 watched, click at 289,27<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 289,27">

10. 👁 watched, 1.6 s after click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 289,27">

11. 👁 watched, click at 159,124<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,124">

12. 👁 watched, 1.6 s after click at 159,124<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 159,124">

13. 👁 watched, type “parent” at 159,331<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, type “parent” at 159,331">

14. after: click at 359,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 359,712">

15. 👁 watched, 1.1 s after click at 159,386<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 159,386">

16. 👁 watched, 2.1 s after click at 159,386<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 159,386">

17. after: click at 159,386<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 159,386">

18. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 160,712">

19. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 160,712">

20. after: click at 160,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 160,712">

21. 👁 watched, 1.1 s after click at 135,390<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 135,390">

22. 👁 watched, click at 53,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 53,712">

23. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 53,712">

24. 👁 watched, 2.1 s after click at 53,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 53,712">

25. after: click at 135,390<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 135,390">

26. 👁 watched, 1.1 s after click at 72,390<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 72,390">

27. 👁 watched, 2.1 s after click at 72,390<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 72,390">

**The screen it ended on**, after: click at 72,390

<img src="final.png" width="512" alt="an address that doesn't look right: the final screen">
