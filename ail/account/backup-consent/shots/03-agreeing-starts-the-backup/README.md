# BackupConsent · agreeing starts the backup

✅ **Holds.** After tapping "I agree" once on the consent screen and finishing the first run, Settings › Family lists "parent@example.com" with "You · Started the family". Settings › Account reads "parent@example.com, Backed up · 5:16 PM", and the family offers "Invite someone". That the backend holds the family is judged from these app screens (the build runs on the Firebase emulators, emptied at New); the emulator's documents were not viewed directly.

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
- a new US install with the backup build, its Firebase emulators emptied at New
- an account signed in on the Welcome as parent@example.com through the emailed sign-in link
- the first run finished with "Skip for now" on Your baby and "Skip" on the tour

**Steps** (19)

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

8. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 159,118">

9. 👁 watched, 4.1 s after click at 159,118<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 4.1 s after click at 159,118">

10. 👁 watched, click at 159,554<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,554">

11. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 159,554">

12. 👁 watched, 4.1 s after click at 159,554<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.1 s after click at 159,554">

13. 👁 watched, click at 159,429<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 159,429">

14. 👁 watched, 1.6 s after click at 159,429<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 159,429">

15. 👁 watched, click at 288,23<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 288,23">

16. 👁 watched, 1.6 s after click at 288,23<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 288,23">

17. 👁 watched, click at 289,27<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 289,27">

18. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 289,27">

19. 👁 watched, 2.1 s after click at 289,27<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 289,27">

**The screen it ended on**, after: click at 159,118

<img src="final.png" width="512" alt="agreeing starts the backup: the final screen">
