# SignInLink · the link in the email signs in

✅ **Holds.** Opening the email's link on this phone brought up the consent "Back up to Google Firebase?" for parent@example.com. After "I agree" the app showed Home, its cloud icon spoken "Backed up · 12:35 AM" (the time of the backup, in the US 12-hour format). Settings › Account's row now reads "parent@example.com" over "Backed up · 12:35 AM".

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
- a fresh US install with backup on the Firebase emulators, with no account and no baby set up
- a sign-in link sent to parent@example.com from Settings › Account, opened from the phone's Mail

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 159,337<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 159,337">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 159,429<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,429">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 289,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 289,27">

8. after: click at 150,124<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 150,124">

9. after: type “parent@example.com” at 159,331<br>
   <img src="step-09.png" width="512" alt="step 9: after: type “parent@example.com” at 159,331">

10. after: click at 159,386<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,386">

11. after: click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,712">

12. after: click at 136,390<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 136,390">

13. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,118">

14. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 159,118">

15. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 159,118">

16. 👁 watched, click at 159,554<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 159,554">

17. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 159,554">

18. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 159,554">

19. 👁 watched, 3.1 s after click at 159,554<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 159,554">

20. 👁 watched, 4.1 s after click at 159,554<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.1 s after click at 159,554">

21. 👁 watched, click at 289,27<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 289,27">

22. after: click at 159,118<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 159,118">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="the link in the email signs in: the final screen">
