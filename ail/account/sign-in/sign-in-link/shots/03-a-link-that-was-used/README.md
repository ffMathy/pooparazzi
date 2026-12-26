# SignInLink · a link that was used

✅ **Holds.** After signing in with the link and signing out, opening the same link again showed the Account screen asking "To finish signing in, enter the email address the link was sent to." After typing parent@example.com and tapping "Sign in", it says "That link has expired or was already used. Send a new one." under the Email field.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a link that was used
Given a phone that signed in with a link and then signed out
When the parent opens the same link again
Then the Account screen asks "To finish signing in, enter the email address the link was sent to."
When the parent types "parent@example.com" and taps "Sign in"
Then it says "That link has expired or was already used. Send a new one."
```

**Test data**

- typed “parent@example.com”
- a new US install with backup on, on the Firebase emulators
- an account for parent@example.com, signed in with the emailed link (consent agreed), then signed out in Settings › Account
- the same, already used sign-in link opened again from Mail

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: type “parent@example.com” at 159,588<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “parent@example.com” at 159,588">

4. after: click at 159,643<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,643">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. after: click at 136,390<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 136,390">

7. after: click at 159,118<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,118">

8. after: click at 159,554<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,554">

9. after: click at 159,429<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,429">

10. after: click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 288,23">

11. after: click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 289,27">

12. after: click at 159,116<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,116">

13. after: click at 159,229<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,229">

14. after: click at 160,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 160,712">

15. after: click at 136,390<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 136,390">

16. after: click at 159,118<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 159,118">

17. after: type “parent@example.com” at 159,290<br>
   <img src="step-17.png" width="512" alt="step 17: after: type “parent@example.com” at 159,290">

18. 👁 watched, 1.1 s after click at 159,345<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 159,345">

19. 👁 watched, 2.1 s after click at 159,345<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 159,345">

20. 👁 watched, 3.1 s after click at 159,345<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after click at 159,345">

21. 👁 watched, 4.1 s after click at 159,345<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 4.1 s after click at 159,345">

**The screen it ended on**, after: click at 159,345

<img src="final.png" width="512" alt="a link that was used: the final screen">
