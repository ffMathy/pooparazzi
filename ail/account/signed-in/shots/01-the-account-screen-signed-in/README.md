# SignedIn · the account screen signed in

✅ **Holds.** Opened from Settings › Account, the screen reads "Signed in as", "parent@example.com" and "Backed up · 12:44 AM" (the time of the backup just made, in the US phone's 12-hour format), with "Back up now", "Sign out" and "Delete account…", and the hint "Signing out keeps the log on this phone."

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
- a fresh US phone with the backup build, on the emptied Firebase emulators
- an account signed in by the emailed link as parent@example.com, agreed to the backup, and backed up at 12:44 AM
- no baby added (the baby step was skipped)

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 605,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 605,712">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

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

**The screen it ended on**, after: click at 159,116

<img src="final.png" width="512" alt="the account screen signed in: the final screen">
