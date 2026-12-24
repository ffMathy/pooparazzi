# BackupConsent · not now signs out

✅ **Holds.** After tapping "Not now, sign out" on the consent screen for parent@example.com, Your baby followed with the hint "Names and birth dates stay on this phone and your watch." After the first run, Settings › Account read "Not signed in" ("Your log is only on this phone"). The Backend screen now shows "Firestore: No documents.", so no users or families exist and nothing was uploaded; only the sign-in itself is listed under Authentication.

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
- a new US install of the build with a backup, on emptied Firebase emulators
- a sign-in as parent@example.com on the Welcome, through the emailed sign-in link opened from Mail
- the first run finished with "Skip for now" on Your baby and "Skip" on the tour

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, type “parent@example.com” at 159,588">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 159,643<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,643">

6. after: click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,712">

7. after: click at 136,390<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 136,390">

8. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,118">

9. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 159,118">

10. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 159,118">

11. 👁 watched, click at 159,603<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,603">

12. 👁 watched, 1.1 s after click at 159,603<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 159,603">

13. 👁 watched, 2.1 s after click at 159,603<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 159,603">

14. 👁 watched, click at 159,429<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 159,429">

15. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 159,429">

16. 👁 watched, click at 288,23<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 288,23">

17. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.2 s after click at 288,23">

18. 👁 watched, click at 289,26<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 289,26">

19. 👁 watched, 1.1 s after click at 289,26<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 289,26">

20. 👁 watched, click at 160,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 160,712">

21. after: click at 159,118<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 159,118">

22. 👁 watched, 1.6 s after click at 194,390<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after click at 194,390">

23. 👁 watched, 3.1 s after click at 194,390<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.1 s after click at 194,390">

**The screen it ended on**, after: click at 194,390

<img src="final.png" width="512" alt="not now signs out: the final screen">
