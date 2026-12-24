# SignedIn · deleting the account with the emailed link

✅ **Holds.** After "Email me a link" the confirmation read "Check your email. Tapping the link in it on this phone deletes your account.", with Cancel and "Send again". Opening the emailed link in Mail on this phone completed the deletion with no further tap: the Account screen is now signed out, with "Continue with Google", the empty Email field and "Email me a sign-in link". The backend can't be viewed directly in the app; its deletion is inferred from the flow ending signed out with neither of the spec's failure messages ("Couldn't delete your backup, so your account was kept. Try again." or "Your backup was deleted, but your account wasn't. Try again.").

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

- an account signed in by email as parent@example.com on the Firebase emulators, deleted through the emailed link

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 79,325<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 79,325">

3. after: click at 231,493<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 231,493">

4. after: click at 160,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,712">

5. after: click at 166,390<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 166,390">

6. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 159,118">

7. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 159,118">

8. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 159,118">

9. 👁 watched, 4.1 s after click at 159,118<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 4.1 s after click at 159,118">

10. 👁 watched, 5.1 s after click at 159,118<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 5.1 s after click at 159,118">

11. 👁 watched, 6.1 s after click at 159,118<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 6.1 s after click at 159,118">

**The screen it ended on**, after: click at 159,118

<img src="final.png" width="512" alt="deleting the account with the emailed link: the final screen">
