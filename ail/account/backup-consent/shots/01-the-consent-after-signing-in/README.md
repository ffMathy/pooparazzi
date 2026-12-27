# BackupConsent · the consent after signing in

✅ **Holds.** After signing in on the Welcome of a new install, a full screen asks "Back up to Google Firebase?" with "You're signed in as parent@example.com. Nothing has been uploaded yet. Before anything is, please agree to this:". It has the paragraphs What is uploaded, Who sees it, Where and Changing your mind, then "Details are in the privacy policy.", and offers "I agree" and "Not now, sign out". The Backend app, opened while the consent was unanswered, showed "No documents." in Firestore; only the sign-in itself was listed, under Authentication.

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
- a new install (New: US, + backup on) with the backend emptied
- a sign-in on the Welcome as parent@example.com, through the emailed link opened in Mail

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 357,712">

3. 👁 watched, 6.1 s after click at 357,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 357,712">

4. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, type “parent@example.com” at 159,588">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

6. after: click at 159,643<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,643">

7. after: click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,712">

8. after: click at 136,390<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 136,390">

9. after: click at 159,118<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,118">

10. after: click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,712">

11. after: click at 194,390<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 194,390">

12. after: click at 160,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,712">

**The screen it ended on**, after: click at 72,390

<img src="final.png" width="512" alt="the consent after signing in: the final screen">
