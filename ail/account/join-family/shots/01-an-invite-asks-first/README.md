# JoinFamily · an invite asks first

✅ **Holds.** With the phone signed in as partner@example.com and parent@example.com's invite link opened from Mail, the screen titled "Family invite" asks "Join parent@example.com's family?" and shows "Your babies and your log on this phone are added to the family's and shared with its members. You'll see theirs too." and "Your first baby and the family's first baby become one baby.", with a Join button and a "Not now" button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an invite asks first
Given a phone signed in as "partner@example.com", and an invite link from "parent@example.com" opened
Then a screen "Family invite" asks "Join parent@example.com's family?" with "Your babies and your log on this phone are added to the family's and shared with its members. You'll see theirs too."
And "Your first baby and the family's first baby become one baby.", with Join and "Not now"
```

**Test data**

- typed “parent@example.com”
- typed “partner@example.com”
- an account parent@example.com, signed in by email link and agreed to the backup, then signed out
- a family invite created by parent@example.com in Settings › Family and sent to Mail
- an account partner@example.com, signed in by email link on the same phone and agreed to the backup

**Steps** (27)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 584,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 584,712">

3. after: click at 356,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 356,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: type “parent@example.com” at 159,588<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “parent@example.com” at 159,588">

6. after: click at 159,643<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,643">

7. after: click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,712">

8. after: click at 136,390<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 136,390">

9. after: click at 159,118<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,118">

10. after: click at 160,554<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,554">

11. after: click at 160,429<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,429">

12. after: click at 288,23<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 288,23">

13. after: click at 289,27<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 289,27">

14. after: wait 1.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 1.5 s">

15. after: click at 85,290<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 85,290">

16. after: click at 159,147<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 159,147">

17. after: click at 159,116<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 159,116">

18. after: wait 1.5 s<br>
   <img src="step-18.png" width="512" alt="step 18: after: wait 1.5 s">

19. after: click at 159,229<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 159,229">

20. after: type “partner@example.com” at 159,331<br>
   <img src="step-20.png" width="512" alt="step 20: after: type “partner@example.com” at 159,331">

21. after: click at 159,386<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 159,386">

22. after: click at 160,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 160,712">

23. after: click at 136,390<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 136,390">

24. after: click at 159,118<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 159,118">

25. after: click at 160,554<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 160,554">

26. after: click at 160,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 160,712">

27. after: click at 136,390<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 136,390">

**The screen it ended on**, after: click at 159,317

<img src="final.png" width="512" alt="an invite asks first: the final screen">
