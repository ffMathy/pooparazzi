# BackupConsent · agreeing starts the backup

✅ **Holds.** After tapping "I agree" once on the consent screen and finishing the first run, Settings › Family lists "parent@example.com" with "You · Started the family". The backend's documents can't be opened directly here; that it holds the family is seen through the app: Settings › Account reads "parent@example.com, Backed up · 12:43 AM" and the family shows this account as its founder, on emulators that were emptied at the new install.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: agreeing starts the backup
Given the consent screen on a new install, signed in on the Welcome as "parent@example.com"
When the parent taps "I agree"
Then the backend holds a family for parent@example.com, and after the first run Settings › Family lists "parent@example.com" with "You · Started the family"
```

**Test data**

- typed “parent@example.com”
- a new US install with the backup build, on emptied Firebase emulators
- an account parent@example.com, signed in on the Welcome through the emailed sign-in link
- first run finished with the baby's details and the tour skipped

**Steps** (32)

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

6. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, type “parent@example.com” at 159,588">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. 👁 watched, 1.1 s after click at 159,643<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,643">

9. 👁 watched, 2.1 s after click at 159,643<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 159,643">

10. 👁 watched, 3.1 s after click at 159,643<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 159,643">

11. 👁 watched, click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 160,712">

12. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 160,712">

13. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 160,712">

14. after: click at 159,643<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,643">

15. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 136,390">

16. 👁 watched, click at 159,118<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 159,118">

17. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 159,118">

18. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 159,118">

19. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 159,118">

20. 👁 watched, click at 159,554<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 159,554">

21. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 159,554">

22. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 159,554">

23. 👁 watched, 3.1 s after click at 159,554<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.1 s after click at 159,554">

24. 👁 watched, click at 159,429<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 159,429">

25. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 159,429">

26. 👁 watched, 2.1 s after click at 159,429<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 159,429">

27. 👁 watched, click at 288,23<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 288,23">

28. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.2 s after click at 288,23">

29. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.2 s after click at 288,23">

30. 👁 watched, click at 289,27<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 289,27">

31. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 289,27">

32. 👁 watched, 2.1 s after click at 289,27<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 289,27">

**The screen it ended on**, after: click at 136,390

<img src="final.png" width="512" alt="agreeing starts the backup: the final screen">
