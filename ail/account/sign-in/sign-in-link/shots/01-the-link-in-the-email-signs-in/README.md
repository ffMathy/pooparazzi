# SignInLink · the link in the email signs in

✅ **Holds.** Opening the emailed link showed the consent "Back up to Google Firebase?" for parent@example.com. After "I agree", Home appeared with its cloud icon spoken "Backed up · 1:13 PM", and Settings › Account's row now reads "parent@example.com" over "Backed up · 1:13 PM" (the time of the backup, in the US phone's 12-hour format).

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
- a fresh US install with the backup build, not signed in, with no baby added
- a sign-in link sent to parent@example.com from Settings › Account and opened from Mail on the same phone
- the account parent@example.com, already created by an earlier sign-in from the Welcome in this session, before the phone was reinstalled

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 289,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 289,27">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: type “parent@example.com” at 159,588<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “parent@example.com” at 159,588">

7. after: click at 159,643<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,643">

8. after: click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,712">

9. after: click at 136,390<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 136,390">

10. after: click at 159,118<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,118">

11. after: click at 160,554<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,554">

12. after: click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 359,712">

13. after: click at 160,337<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,337">

14. after: click at 160,429<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 160,429">

15. after: click at 288,23<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 288,23">

16. after: click at 289,27<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 289,27">

17. after: wait 1.5 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 1.5 s">

18. after: type “parent@example.com” at 159,331<br>
   <img src="step-18.png" width="512" alt="step 18: after: type “parent@example.com” at 159,331">

19. after: click at 159,386<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 159,386">

20. after: click at 160,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 160,712">

21. after: click at 136,390<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 136,390">

22. after: click at 159,118<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 159,118">

23. after: click at 160,554<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 160,554">

**The screen it ended on**, after: click at 289,27

<img src="final.png" width="512" alt="the link in the email signs in: the final screen">
