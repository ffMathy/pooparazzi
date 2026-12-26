# BackupConsent · not now signs out

✅ **Holds.** After one tap on "Not now, sign out", Your baby followed with the hint "Names and birth dates stay on this phone and your watch." After the first run, Settings › Account read "Not signed in". The Backend screen now shows Firestore with "No documents.", so no users or families were uploaded; only the sign-in account parent@example.com is listed under Authentication.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: not now signs out
Given the consent screen on a new install, signed in on the Welcome as "parent@example.com"
When the parent taps "Not now, sign out"
Then Your baby follows, its hint reading "Names and birth dates stay on this phone and your watch."
And after the first run, Settings › Account reads "Not signed in", and nothing was uploaded
```

**Test data**

- typed “parent@example.com”
- a new US install with the backup build, on emptied Firebase emulators
- a sign-in on the Welcome as parent@example.com, through the emailed link opened in Mail
- the first run finished with "Skip for now" on Your baby and Skip on the tour

**Steps** (34)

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

14. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 159,118">

15. 👁 watched, 4.1 s after click at 159,118<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 159,118">

16. 👁 watched, click at 159,603<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 159,603">

17. 👁 watched, 2.1 s after click at 159,603<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 159,603">

18. 👁 watched, 4.1 s after click at 159,603<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.1 s after click at 159,603">

19. 👁 watched, click at 159,429<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 159,429">

20. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 159,429">

21. 👁 watched, 2.1 s after click at 159,429<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 159,429">

22. 👁 watched, click at 288,23<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 288,23">

23. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.2 s after click at 288,23">

24. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.2 s after click at 288,23">

25. 👁 watched, click at 289,27<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 289,27">

26. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 289,27">

27. 👁 watched, scroll down at 640,620<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, scroll down at 640,620">

28. after: click at 136,390<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 136,390">

29. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 160,712">

30. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 160,712">

31. after: click at 160,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 160,712">

32. 👁 watched, 1.1 s after click at 194,390<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 194,390">

33. 👁 watched, 2.1 s after click at 194,390<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 194,390">

34. 👁 watched, 3.1 s after click at 194,390<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 3.1 s after click at 194,390">

**The screen it ended on**, after: click at 194,390

<img src="final.png" width="512" alt="not now signs out: the final screen">
