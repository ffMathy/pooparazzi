# SignedIn · deleting the account with the emailed link

✅ **Holds.** After "Email me a link" the confirmation read "Check your email. Tapping the link in it on this phone deletes your account.", with Cancel and "Send again". After opening the emailed link in Mail on this phone, the backend's Authentication › Users said "No users.", and the Account screen is signed out: it shows "Continue with Google", the Email field and "Email me a sign-in link". Outside what this scenario states: a bare families document (families/ft2ErLJ9h2R9Q3xJkb3M, with only createdBy and createdAt) was still in the backend after the deletion, which may be worth checking against the spec's decision that deleting leaves the family and removes what the backend holds for the account.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: deleting the account with the emailed link
Given the confirmation "Delete account?" of an account signed in by email as "parent@example.com"
When the parent taps "Email me a link"
Then it reads "Check your email. Tapping the link in it on this phone deletes your account.", with Cancel and "Send again"
When the parent opens the link in the email on this phone
Then the account is deleted from the backend, and the Account screen is signed out
```

**Test data**

- an account signed in by email as parent@example.com, on the build with a backup (Firebase emulators), deleted by this scenario
- a deletion email sent to parent@example.com, its link opened in the phone's Mail

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 79,325<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 79,325">

3. after: click at 231,493<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 231,493">

4. after: click at 160,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,712">

5. after: click at 136,390<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 136,390">

6. after: click at 159,118<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,118">

7. after: click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,712">

8. after: click at 194,390<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 194,390">

9. after: click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,712">

**The screen it ended on**, after: click at 72,390

<img src="final.png" width="512" alt="deleting the account with the emailed link: the final screen">
