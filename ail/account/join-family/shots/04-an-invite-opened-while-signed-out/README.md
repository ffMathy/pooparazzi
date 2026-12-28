# JoinFamily · an invite opened while signed out

✅ **Holds.** After opening parent@example.com's invite while signed out, the Account screen read "Sign in to join the family." (seen earlier, before typing the partner's email). After signing in by email as partner@example.com and tapping "I agree", the "Family invite" screen asks "Join parent@example.com's family?", with Join and "Not now".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an invite opened while signed out
Given a phone signed out, on the Account screen, and an invite link from "parent@example.com" opened
Then the Account screen reads "Sign in to join the family."
When the partner signs in by email as "partner@example.com" and taps "I agree"
Then the join screen asks "Join parent@example.com's family?"
```

**Test data**

- typed “parent@example.com”
- typed “partner@example.com”
- an account parent@example.com, signed in by email link and agreed to the backup, then signed out
- a family invite from parent@example.com, sent by Mail
- an account partner@example.com, signed in by email link and agreed to the backup

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 356,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 356,712">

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

12. after: wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1 s">

13. after: click at 85,290<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 85,290">

14. after: click at 159,147<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,147">

15. after: click at 159,116<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,116">

16. after: wait 1 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 1 s">

17. after: click at 159,229<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 159,229">

18. after: click at 160,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 160,712">

19. after: click at 136,390<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 136,390">

20. after: click at 159,217<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 159,217">

21. after: type “partner@example.com” at 159,357<br>
   <img src="step-21.png" width="512" alt="step 21: after: type “partner@example.com” at 159,357">

22. after: click at 159,412<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 159,412">

23. after: click at 160,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 160,712">

24. after: click at 136,390<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 136,390">

25. after: click at 159,118<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 159,118">

**The screen it ended on**, after: click at 159,554

<img src="final.png" width="512" alt="an invite opened while signed out: the final screen">
