# BackupConsent · the consent after signing in

✅ **Holds.** After signing in on the Welcome of a new install, a full screen asks "Back up to Google Firebase?" with "You're signed in as parent@example.com. Nothing has been uploaded yet. Before anything is, please agree to this:". It has the paragraphs "What is uploaded", "Who sees it", "Where" and "Changing your mind", then "Details are in the privacy policy.", and offers "I agree" and "Not now, sign out". The Backend screen, opened from Home before agreeing, showed Firestore with "No documents." and only the sign-in's Auth user, so no users or families were stored.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the consent after signing in
Given a new install that has just signed in on the Welcome as "parent@example.com", not agreed on this phone
Then a full screen asks "Back up to Google Firebase?" with "You're signed in as parent@example.com. Nothing has been uploaded yet. Before anything is, please agree to this:"
And it says what is uploaded, who sees it, where, and how to change one's mind, then "Details are in the privacy policy."
And it offers "I agree" and "Not now, sign out"
And nothing is in the backend yet
```

**Test data**

- typed “parent@example.com”
- a new US install with the backup build, on emptied Firebase emulators
- the account parent@example.com, signed in through the emailed sign-in link, consent not answered

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, type “parent@example.com” at 159,588">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. 👁 watched, 1.1 s after click at 159,643<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 159,643">

6. 👁 watched, 2.1 s after click at 159,643<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 159,643">

7. 👁 watched, 3.1 s after click at 159,643<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 159,643">

8. 👁 watched, click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 160,712">

9. after: click at 159,643<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,643">

10. after: click at 136,390<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 136,390">

11. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 159,118">

12. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 159,118">

13. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 159,118">

14. 👁 watched, click at 160,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 160,712">

15. after: click at 159,118<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,118">

16. 👁 watched, 1.6 s after click at 194,390<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 194,390">

17. 👁 watched, click at 160,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 160,712">

18. after: click at 194,390<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 194,390">

19. 👁 watched, 1.6 s after click at 72,390<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 72,390">

20. 👁 watched, 3.1 s after click at 72,390<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after click at 72,390">

**The screen it ended on**, after: click at 72,390

<img src="final.png" width="512" alt="the consent after signing in: the final screen">
