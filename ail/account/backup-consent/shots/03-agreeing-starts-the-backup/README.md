# BackupConsent · agreeing starts the backup

✅ **Holds.** After tapping "I agree" and finishing the first run, Settings › Family lists "parent@example.com" with "You · Started the family". Settings › Account reads "parent@example.com", "Backed up · 1:38 AM", in the build running on the Firebase emulators, which were emptied at New. The backend's documents can't be viewed directly on this screen, so the family's existence there is judged from the app's own Family and backup status.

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
- a new US install with + backup on, the emulators emptied at New
- an account parent@example.com, signed in on the Welcome through the emailed link
- the family started by parent@example.com on tapping "I agree"; Your baby and the tour were skipped, so no baby was added

**Steps** (12)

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

**The screen it ended on**, after: scroll down at 640,620

<img src="final.png" width="512" alt="agreeing starts the backup: the final screen">
