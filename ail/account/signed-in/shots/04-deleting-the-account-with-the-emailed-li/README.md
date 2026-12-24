# SignedIn · deleting the account with the emailed link

✅ **Holds.** After tapping "Email me a link", the confirmation read "Check your email. Tapping the link in it on this phone deletes your account.", with Cancel and "Send again". Opening the newest link in the phone's Mail left the Account screen signed out: it shows "Continue with Google", the Email field and "Email me a sign-in link", and still does after reopening the app. The Backend screen's Authentication &gt; Users said "No users.", so parent@example.com is deleted. Outside this scenario's Then lines: a bare families document with only createdBy and createdAt was still in Firestore after the deletion.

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

- an account signed in by email as parent@example.com, with backup on, on the local Firebase emulators
- a deletion link emailed to parent@example.com and opened from the phone's Mail

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 79,325<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 79,325">

3. after: click at 231,493<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 231,493">

4. after: click at 161,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 161,712">

5. after: click at 136,390<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 136,390">

6. after: click at 159,118<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,118">

7. after: click at 161,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 161,712">

8. after: click at 194,390<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 194,390">

9. after: click at 161,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 161,712">

**The screen it ended on**, after: click at 72,390

<img src="final.png" width="512" alt="deleting the account with the emailed link: the final screen">
