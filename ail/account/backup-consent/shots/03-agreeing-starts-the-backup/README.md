# BackupConsent · agreeing starts the backup

✅ **Holds.** After "I agree", the Backend shows families/2i4RWclAPHuu5jmSQe3y, created by the user parent@example.com, with a members document whose email is "parent@example.com", and the user's familyId points to that family. After the first run, Settings › Family listed "parent@example.com" with "You · Started the family" (seen on the earlier Settings screen).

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
- a new US install with + backup on, on emptied Firebase emulators
- an account for parent@example.com, signed in on the Welcome through the emailed sign-in link
- the first run finished with "Skip for now" on Your baby and the tour skipped

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 357,712">

3. after: type “parent@example.com” at 160,588<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “parent@example.com” at 160,588">

4. after: click at 159,643<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,643">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. after: click at 136,390<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 136,390">

7. after: click at 159,118<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,118">

8. after: click at 160,554<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,554">

9. after: click at 160,429<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,429">

10. after: click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 288,23">

11. after: click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 289,27">

12. after: wait 1.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1.5 s">

13. after: click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,712">

**The screen it ended on**, after: click at 194,390

<img src="final.png" width="512" alt="agreeing starts the backup: the final screen">
