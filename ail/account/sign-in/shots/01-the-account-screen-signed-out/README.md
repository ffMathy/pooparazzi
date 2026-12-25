# SignIn · the account screen signed out

✅ **Holds.** Settings › Account read "Not signed in" and "Your log is only on this phone. Sign in to back it up." The Account screen it opened shows both paragraphs word for word ("Without an account, everything you log is saved only on this phone and your watch..." and "You can create an account at any time in Settings..."), then "Continue with Google", "or use email", an Email field, "Email me a sign-in link" and "By continuing you agree to the privacy policy." Neither the screen nor the screen reader list has a password field, "Forgot password?" or "Create account".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the account screen signed out
Given a build with a backup, nobody signed in, the Welcome answered with "Continue without an account"
When the parent opens Settings › Account, whose row reads "Not signed in" and "Your log is only on this phone. Sign in to back it up."
Then it reads "Without an account, everything you log is saved only on this phone and your watch. If the phone is lost or reset, the log is lost with it." and "You can create an account at any time in Settings. Everything logged until then is backed up as soon as you do, and you can share it with your family."
And it offers "Continue with Google", then "or use email" with an Email field and "Email me a sign-in link", and "By continuing you agree to the privacy policy."
And there is no password field, no "Forgot password?" and no "Create account"
```

**Test data**

- a fresh US install of the build with a backup, nobody signed in, Welcome answered with "Continue without an account", the baby step and intro tour skipped

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 604,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 604,712">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 159,337<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 159,337">

8. 👁 watched, 1.1 s after click at 159,337<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,337">

9. 👁 watched, 2.1 s after click at 159,337<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 159,337">

10. 👁 watched, click at 159,429<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,429">

11. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 159,429">

12. 👁 watched, 2.1 s after click at 159,429<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 159,429">

13. 👁 watched, click at 288,23<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 288,23">

14. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.2 s after click at 288,23">

15. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.2 s after click at 288,23">

16. 👁 watched, click at 289,27<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 289,27">

17. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 289,27">

18. 👁 watched, click at 159,124<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 159,124">

19. 👁 watched, 1.1 s after click at 159,124<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 159,124">

20. 👁 watched, 2.1 s after click at 159,124<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 159,124">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="the account screen signed out: the final screen">
