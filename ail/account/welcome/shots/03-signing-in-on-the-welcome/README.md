# Welcome · signing in on the welcome

✅ **Holds.** After "Email me a sign-in link" the second card read "Check your email"; opening the link from Mail brought the consent "Back up to Google Firebase?"; after "I agree" the screen shows "Your baby" with the hint "Names and birth dates are shared with your family and kept in your backup."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: signing in on the welcome
Given the Welcome
When the parent types "parent@example.com", taps "Email me a sign-in link" and opens the link in the email
Then the second card reads "Check your email" until the link is opened, and then the consent asks "Back up to Google Firebase?"
And after "I agree", Your baby follows, its hint reading "Names and birth dates are shared with your family and kept in your backup."
```

**Test data**

- typed “parent@example.com”
- a new US install of the build with a backup, nobody signed in
- an account for parent@example.com, signed in through the emailed link on the Firebase emulators

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, type “parent@example.com” at 159,588">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. 👁 watched, 1.1 s after click at 159,643<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,643">

9. 👁 watched, 2.1 s after click at 159,643<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 159,643">

10. 👁 watched, click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 160,712">

11. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 160,712">

12. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 160,712">

13. after: click at 159,643<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,643">

14. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 136,390">

15. 👁 watched, click at 159,118<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 159,118">

16. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,118">

17. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 159,118">

18. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 159,118">

19. 👁 watched, 4.1 s after click at 159,118<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 159,118">

20. 👁 watched, click at 159,554<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 159,554">

21. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 159,554">

22. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 159,554">

23. 👁 watched, 3.1 s after click at 159,554<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.1 s after click at 159,554">

24. 👁 watched, 4.1 s after click at 159,554<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 4.1 s after click at 159,554">

25. 👁 watched, 5.1 s after click at 159,554<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 5.1 s after click at 159,554">

**The screen it ended on**, after: click at 136,390

<img src="final.png" width="512" alt="signing in on the welcome: the final screen">
