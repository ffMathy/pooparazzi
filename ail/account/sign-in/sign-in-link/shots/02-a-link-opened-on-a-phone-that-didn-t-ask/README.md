# SignInLink · a link opened on a phone that didn't ask for it

✅ **Holds.** Opening the link another phone asked for showed the card "To finish signing in, enter the email address the link was sent to." with the Email field and "Sign in". After typing parent@example.com and tapping "Sign in", the consent asks "Back up to Google Firebase?" and reads "You're signed in as parent@example.com."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a link opened on a phone that didn't ask for it
Given a new install showing the Welcome, and a sign-in link to parent@example.com that another phone asked for
When the parent opens the link on this phone
Then the card asks "To finish signing in, enter the email address the link was sent to.", with the Email field and "Sign in"
When the parent types "parent@example.com" and taps "Sign in"
Then the consent asks "Back up to Google Firebase?" for parent@example.com
```

**Test data**

- typed “parent@example.com”
- a new install (New: US, with + backup) showing the Welcome
- a sign-in link to parent@example.com asked for by another phone, from the phone's Mail

**Steps** (26)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, click at 161,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 161,712">

7. 👁 watched, 1.1 s after click at 161,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 161,712">

8. 👁 watched, 2.1 s after click at 161,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 161,712">

9. 👁 watched, click at 136,395<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 136,395">

10. 👁 watched, 1.1 s after click at 136,395<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 136,395">

11. 👁 watched, 2.1 s after click at 136,395<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 136,395">

12. 👁 watched, click at 159,247<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,247">

13. 👁 watched, 1.1 s after click at 159,247<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,247">

14. 👁 watched, 2.1 s after click at 159,247<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 159,247">

15. 👁 watched, click at 159,118<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 159,118">

16. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,118">

17. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 159,118">

18. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 159,118">

19. 👁 watched, 4.1 s after click at 159,118<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 159,118">

20. 👁 watched, type “parent@example.com” at 159,548<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, type “parent@example.com” at 159,548">

21. after: click at 359,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 359,712">

22. 👁 watched, 1.1 s after click at 159,602<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 159,602">

23. 👁 watched, 2.1 s after click at 159,602<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 159,602">

24. 👁 watched, 3.1 s after click at 159,602<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 159,602">

25. 👁 watched, 4.1 s after click at 159,602<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 4.1 s after click at 159,602">

26. 👁 watched, 5.1 s after click at 159,602<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 5.1 s after click at 159,602">

**The screen it ended on**, after: click at 159,602

<img src="final.png" width="512" alt="a link opened on a phone that didn't ask for it: the final screen">
