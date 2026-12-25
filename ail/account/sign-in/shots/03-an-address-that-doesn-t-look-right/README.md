# SignIn · an address that doesn't look right

✅ **Holds.** After typing "parent" and tapping "Email me a sign-in link" once, the Account screen says "Enter a valid email address" under the Email field and stays on the form, without "Check your email". The phone's Mail showed no email to "parent", only two to parent@example.com, which fit the earlier scenario's send and "Send again".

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

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “parent” at 150,331<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “parent” at 150,331">

3. after: type “parent”<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “parent”">

4. after: click at 26,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 26,27">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: click at 159,124<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,124">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: type “parent” at 150,331<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “parent” at 150,331">

9. 👁 watched, 0.6 s after click at 159,386<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 159,386">

10. 👁 watched, 1.1 s after click at 159,386<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 159,386">

11. 👁 watched, 1.6 s after click at 159,386<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 159,386">

12. 👁 watched, 2.1 s after click at 159,386<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 159,386">

13. 👁 watched, 2.6 s after click at 159,386<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.6 s after click at 159,386">

14. 👁 watched, 3.1 s after click at 159,386<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 159,386">

15. after: click at 159,386<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,386">

16. after: click at 160,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 160,712">

17. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 136,390">

18. 👁 watched, click at 54,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 54,712">

19. 👁 watched, 1.1 s after click at 54,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 54,712">

20. 👁 watched, 2.1 s after click at 54,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 54,712">

21. after: click at 136,390<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 136,390">

22. 👁 watched, 1.1 s after click at 72,390<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 72,390">

23. 👁 watched, 2.1 s after click at 72,390<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 72,390">

**The screen it ended on**, after: click at 72,390

<img src="final.png" width="512" alt="an address that doesn't look right: the final screen">
