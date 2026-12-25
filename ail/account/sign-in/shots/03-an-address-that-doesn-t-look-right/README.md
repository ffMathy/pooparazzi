# SignIn · an address that doesn't look right

✅ **Holds.** With "parent" in the Email field, one tap on "Email me a sign-in link" shows "Enter a valid email address" in red under the field. The screen stays on the form and never shows "Check your email". Mail, opened after the tap, held no email to "parent". It held only two to parent@example.com, an address not typed in this run, which match the earlier scenario's send and "Send again". I did not open Mail before the tap to compare.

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
- a freshly installed app (US) with a backup, nobody signed in, Welcome answered with "Continue without an account", baby details and tour skipped
- the invalid address "parent" typed in the Email field

**Steps** (26)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “parent” at 150,330<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “parent” at 150,330">

3. after: press Control+A<br>
   <img src="step-03.png" width="512" alt="step 3: after: press Control+A">

4. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, click at 159,337<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 159,337">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 159,429<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,429">

9. after: click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 288,23">

10. after: click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 289,27">

11. after: wait 1.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1.5 s">

12. after: click at 150,124<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 150,124">

13. after: type “parent” at 150,331<br>
   <img src="step-13.png" width="512" alt="step 13: after: type “parent” at 150,331">

14. 👁 watched, 0.6 s after click at 159,386<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 159,386">

15. 👁 watched, 1.1 s after click at 159,386<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 159,386">

16. 👁 watched, 1.6 s after click at 159,386<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 159,386">

17. 👁 watched, 2.1 s after click at 159,386<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 159,386">

18. after: click at 159,386<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 159,386">

19. after: click at 160,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 160,712">

20. 👁 watched, 1.1 s after click at 135,390<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 135,390">

21. 👁 watched, click at 53,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 53,712">

22. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 53,712">

23. 👁 watched, 2.1 s after click at 53,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 53,712">

24. after: click at 135,390<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 135,390">

25. 👁 watched, 1.1 s after click at 72,390<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 72,390">

26. 👁 watched, 2.1 s after click at 72,390<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 72,390">

**The screen it ended on**, after: click at 72,390

<img src="final.png" width="512" alt="an address that doesn't look right: the final screen">
