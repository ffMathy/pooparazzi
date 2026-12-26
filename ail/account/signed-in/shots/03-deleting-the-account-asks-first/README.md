# SignedIn · deleting the account asks first

✅ **Holds.** Signed in as parent@example.com, tapping "Delete account…" opened "Delete account?" in place, with the body text, "We'll email you a link to confirm. Open it on this phone.", Cancel and "Email me a link" as the spec states. After tapping Cancel the confirmation closed, and the Account screen shows "Back up now", "Sign out" and "Delete account…" again.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: deleting the account asks first
Given the Account screen signed in by email
When the parent taps "Delete account…"
Then "Delete account?" asks in place, saying "This deletes your account and your place in the family. If you're the family's only member, its backup is deleted too. The log on this phone stays."
And "We'll email you a link to confirm. Open it on this phone.", with Cancel and "Email me a link"
When the parent taps Cancel
Then the confirmation closes and "Delete account…" is back
```

**Test data**

- typed “parent@example.com”
- an email account parent@example.com, signed in with the emailed link on the local emulators, agreed to the backup and backed up at 7:41 AM

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 158,125<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 158,125">

3. after: type “parent@example.com” at 158,331<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “parent@example.com” at 158,331">

4. after: click at 159,386<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,386">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. after: click at 136,390<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 136,390">

7. after: click at 159,118<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,118">

8. after: click at 159,554<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,554">

9. after: click at 289,27<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 289,27">

10. after: click at 158,116<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 158,116">

11. after: click at 79,325<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 79,325">

**The screen it ended on**, after: click at 142,493

<img src="final.png" width="512" alt="deleting the account asks first: the final screen">
