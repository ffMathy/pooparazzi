# SignedIn · the account screen signed in

✅ **Holds.** After opening Settings › Account, the screen reads "Signed in as", "parent@example.com" and "Backed up · 7:39 AM" (the backup's time, in the US phone's 12-hour format), with "Back up now", "Sign out" and "Delete account…", and the hint "Signing out keeps the log on this phone."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the account screen signed in
Given a phone signed in by email as "parent@example.com", agreed to the backup, and backed up just now
When the parent opens Settings › Account
Then it reads "Signed in as" and "parent@example.com", "Backed up ·" and the backup's time ("Backed up · 14:31"), with "Back up now", "Sign out" and "Delete account…"
And "Signing out keeps the log on this phone."
```

**Test data**

- typed “parent@example.com”
- a fresh US phone with the backup build, on the Firebase emulators
- an account signed in by the emailed link as parent@example.com, agreed to the backup, and backed up at 7:39 AM
- the baby's details and the welcome tour skipped

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, type “parent@example.com” at 159,588">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. 👁 watched, 1.1 s after click at 159,643<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 159,643">

7. 👁 watched, 2.1 s after click at 159,643<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 159,643">

8. 👁 watched, click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 160,712">

9. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 160,712">

10. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 160,712">

11. after: click at 159,643<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,643">

12. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 136,390">

13. 👁 watched, click at 159,118<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 159,118">

14. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,118">

15. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 159,118">

16. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 159,118">

17. 👁 watched, click at 160,554<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 160,554">

18. 👁 watched, 1.1 s after click at 160,554<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 160,554">

19. 👁 watched, 2.1 s after click at 160,554<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 160,554">

20. 👁 watched, 3.1 s after click at 160,554<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after click at 160,554">

21. 👁 watched, click at 160,429<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 160,429">

22. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 160,429">

23. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 160,429">

24. 👁 watched, click at 288,23<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 288,23">

25. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 288,23">

26. 👁 watched, click at 289,27<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 289,27">

27. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 289,27">

28. 👁 watched, click at 159,116<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 159,116">

29. 👁 watched, 1.1 s after click at 159,116<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 159,116">

30. 👁 watched, 2.1 s after click at 159,116<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 159,116">

**The screen it ended on**, after: click at 136,390

<img src="final.png" width="512" alt="the account screen signed in: the final screen">
