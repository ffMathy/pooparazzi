# BackupConsent · not now signs out

✅ **Holds.** After tapping "Not now, sign out" once, Your baby followed with the hint "Names and birth dates stay on this phone and your watch." After the first run, Settings › Account read "Not signed in, Your log is only on this phone." The Backend view now shows Firestore with "No documents.", so no users or families were uploaded; only the sign-in's own Authentication record for parent@example.com exists.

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
- an account for parent@example.com, signed in on the Welcome through the emailed link, then signed out from the consent screen
- the first run finished with no baby details ("Skip for now") and the intro tour skipped

**Steps** (36)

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

17. 👁 watched, click at 159,603<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 159,603">

18. 👁 watched, 1.1 s after click at 159,603<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 159,603">

19. 👁 watched, 2.1 s after click at 159,603<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 159,603">

20. 👁 watched, 3.1 s after click at 159,603<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after click at 159,603">

21. 👁 watched, click at 159,429<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 159,429">

22. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 159,429">

23. 👁 watched, 2.1 s after click at 159,429<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 159,429">

24. 👁 watched, click at 288,23<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 288,23">

25. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.2 s after click at 288,23">

26. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.2 s after click at 288,23">

27. 👁 watched, click at 289,27<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 289,27">

28. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 289,27">

29. 👁 watched, scroll down at 640,120<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, scroll down at 640,120">

30. after: click at 136,390<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 136,390">

31. after: scroll up at 640,120<br>
   <img src="step-31.png" width="512" alt="step 31: after: scroll up at 640,120">

32. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 160,712">

33. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 160,712">

34. after: click at 160,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 160,712">

35. 👁 watched, 1.1 s after click at 194,390<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 194,390">

36. 👁 watched, 2.1 s after click at 194,390<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 194,390">

**The screen it ended on**, after: click at 194,390

<img src="final.png" width="512" alt="not now signs out: the final screen">
