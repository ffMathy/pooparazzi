# SignedIn · deleting the account with the emailed link

✅ **Holds.** After one tap on "Email me a link" the confirmation read "Check your email. Tapping the link in it on this phone deletes your account.", with Cancel and "Send again". Opening the link from the phone's Mail app left the Account screen signed out, with the Email field and "Email me a sign-in link" (seen in an earlier step). The Backend app now shows "No users." under Authentication, so the account is deleted. For the reviewer: Firestore still lists one document, families/kk33pBlrjX6-18qrFjCa, with only createdBy and createdAt. The scenario doesn't mention it and I didn't establish whether it belonged to this account, but the spec's how says what the backend holds for the account must go with it, so it is worth checking.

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

- an account signed in by email as parent@example.com, on the build with a backup (Firebase emulators)
- the account-deletion email sent by "Email me a link", its link opened from the phone's Mail app

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 79,325<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 79,325">

3. after: click at 231,493<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 231,493">

4. after: click at 160,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,712">

5. after: click at 135,390<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 135,390">

6. after: click at 159,118<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,118">

7. after: click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,712">

**The screen it ended on**, after: click at 194,390

<img src="final.png" width="512" alt="deleting the account with the emailed link: the final screen">
