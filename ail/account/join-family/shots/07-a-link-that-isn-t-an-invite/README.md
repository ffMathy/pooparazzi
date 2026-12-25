# JoinFamily · a link that isn't an invite

❌ **Does not hold.** Signed in as partner@example.com, I opened https://demo-pooparazzi.web.app/join/short with 'Open it on this phone' (twice, the second time after checking the link field and watching for 4 s). The app only shows the Settings screen (Account, Family, Baby, Appearance). No 'Family invite' screen appears, and neither "This invite link isn't valid." nor Done is shown; the scenario says the join screen says "This invite link isn't valid.", with Done.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a link that isn't an invite
Given a phone signed in as "partner@example.com"
When the partner opens the link https://demo-pooparazzi.web.app/join/short
Then the join screen says "This invite link isn't valid.", with Done
```

**Test data**

- typed “https://demo-pooparazzi.web.app/join/sh…”

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,123<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,123">

3. after: click at 289,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 289,27">

4. after: click at 160,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,712">

5. after: click at 136,390<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 136,390">

6. after: scroll down at 159,500<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 159,500">

7. after: type “https://demo-pooparazzi.web.app/join/sh…” at 159,583<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “https://demo-pooparazzi.web.app/join/sh…” at 159,583">

8. after: click at 159,627<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,627">

9. after: click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,712">

10. after: click at 136,390<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 136,390">

11. after: scroll down at 159,500<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 159,500">

12. after: type “https://demo-pooparazzi.web.app/join/sh…” at 159,583<br>
   <img src="step-12.png" width="512" alt="step 12: after: type “https://demo-pooparazzi.web.app/join/sh…” at 159,583">

13. 👁 watched, 0.6 s after click at 159,627<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 159,627">

14. 👁 watched, 1.1 s after click at 159,627<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,627">

15. 👁 watched, 1.6 s after click at 159,627<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 159,627">

16. 👁 watched, 2.1 s after click at 159,627<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 159,627">

17. 👁 watched, 2.6 s after click at 159,627<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 159,627">

18. 👁 watched, 3.1 s after click at 159,627<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 159,627">

19. 👁 watched, 3.6 s after click at 159,627<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.6 s after click at 159,627">

20. 👁 watched, 4.1 s after click at 159,627<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.1 s after click at 159,627">

**The screen it ended on**, after: click at 159,627

<img src="final.png" width="512" alt="a link that isn't an invite: the final screen">
