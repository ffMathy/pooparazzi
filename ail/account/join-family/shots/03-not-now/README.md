# JoinFamily · not now

✅ **Holds.** After tapping "Not now" on the join screen for parent@example.com's invite, the app showed Home. Settings › Family now lists only "partner@example.com" ("You · Started the family"), with "Only you so far. Invite someone to share the log and the babies."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: not now
Given the join screen for parent@example.com's invite
When the partner taps "Not now"
Then Home, and Settings › Family still lists only "partner@example.com"
```

**Test data**

- typed “parent@example.com”
- typed “partner@example.com”
- an account parent@example.com, signed in by email link and agreed to the backup, which sent a family invite link to Mail and then signed out
- an account partner@example.com, signed in by email link on the same phone and agreed to the backup, which opened that invite link from Mail

**Steps** (28)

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

6. after: click at 136,395<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 136,395">

7. after: click at 159,118<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,118">

8. after: click at 160,554<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,554">

9. after: click at 159,429<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,429">

10. after: click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 288,23">

11. after: click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 289,27">

12. after: click at 85,290<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 85,290">

13. after: wait 2 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 2 s">

14. after: click at 159,147<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,147">

15. after: click at 159,116<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,116">

16. after: click at 159,229<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 159,229">

17. after: type “partner@example.com” at 159,331<br>
   <img src="step-17.png" width="512" alt="step 17: after: type “partner@example.com” at 159,331">

18. after: click at 159,386<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 159,386">

19. after: click at 160,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 160,712">

20. after: click at 136,395<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 136,395">

21. after: click at 159,118<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 159,118">

22. after: click at 160,554<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 160,554">

23. after: click at 160,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 160,712">

24. after: click at 136,395<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 136,395">

25. after: click at 159,317<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 159,317">

26. after: click at 159,322<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 159,322">

27. after: wait 1.5 s<br>
   <img src="step-27.png" width="512" alt="step 27: after: wait 1.5 s">

28. after: click at 289,27<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 289,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="not now: the final screen">
