# SignIn · an address that doesn't look right

✅ **Holds.** After typing "parent" and tapping "Email me a sign-in link", the Account screen says "Enter a valid email address" under the Email field and stays on the form instead of showing "Check your email". No email was sent to "parent": the phone's Mail, opened twice after the tap, listed the same 2 emails both times, both addressed to parent@example.com, an address not typed in this scenario.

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
- a fresh US install with a backup, continued without an account, baby step and tour skipped
- the invalid address "parent" typed in the Email field

**Steps** (33)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 159,337<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 159,337">

5. 👁 watched, 1.6 s after click at 159,337<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 159,337">

6. 👁 watched, click at 159,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 159,429">

7. 👁 watched, 1.6 s after click at 159,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 159,429">

8. 👁 watched, click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 288,23">

9. 👁 watched, 1.7 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.7 s after click at 288,23">

10. 👁 watched, click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 289,27">

11. 👁 watched, 1.6 s after click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 289,27">

12. 👁 watched, click at 159,125<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,125">

13. 👁 watched, 1.6 s after click at 159,125<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 159,125">

14. 👁 watched, type “parent” at 159,331<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, type “parent” at 159,331">

15. after: click at 359,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 359,712">

16. 👁 watched, 1.1 s after click at 159,386<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,386">

17. 👁 watched, 2.1 s after click at 159,386<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 159,386">

18. 👁 watched, click at 160,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 160,712">

19. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 160,712">

20. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 160,712">

21. after: click at 159,386<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 159,386">

22. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 136,390">

23. 👁 watched, click at 160,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 160,712">

24. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 160,712">

25. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 160,712">

26. after: click at 136,390<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 136,390">

27. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 136,390">

28. 👁 watched, click at 160,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 160,712">

29. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 160,712">

30. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 160,712">

31. after: click at 136,390<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 136,390">

32. 👁 watched, 1.1 s after click at 72,390<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 72,390">

33. 👁 watched, 2.1 s after click at 72,390<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 72,390">

**The screen it ended on**, after: click at 72,390

<img src="final.png" width="512" alt="an address that doesn't look right: the final screen">
