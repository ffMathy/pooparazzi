# SignInLink · the link in the email signs in

✅ **Holds.** Opening the emailed link on this phone showed the consent "Back up to Google Firebase?" for parent@example.com. After "I agree" (and skipping the first-run baby step and tour), Home's cloud icon was spoken "Backed up · 9:14 PM", and Settings › Account's row now reads "parent@example.com" over "Backed up · 9:14 PM", the time of the backup in the US phone's 12-hour format.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the link in the email signs in
Given the Account screen reading "Check your email" for parent@example.com
When the parent opens the link in the email on this phone
Then the consent asks "Back up to Google Firebase?" for parent@example.com
And after "I agree", Home, its cloud icon spoken "Backed up · 14:31" (the time of the backup), and Settings › Account's row reads "parent@example.com" over "Backed up · 14:31"
```

**Test data**

- typed “parent@example.com”
- a fresh US install of the build with backup, on the emptied Firebase emulators
- a sign-in link requested for parent@example.com from the Welcome, opened from the phone's Mail app
- the account parent@example.com, created by that link, with backup agreed to and no baby added

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 584,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 584,712">

3. after: click at 356,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 356,712">

4. after: wait 8 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 8 s">

5. after: type “parent@example.com” at 160,589<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “parent@example.com” at 160,589">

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

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="the link in the email signs in: the final screen">
