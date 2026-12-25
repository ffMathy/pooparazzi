# BackupConsent · the consent after signing in

✅ **Holds.** After signing in on the Welcome through the emailed link, a full screen asks "Back up to Google Firebase?" with "You're signed in as parent@example.com. Nothing has been uploaded yet. Before anything is, please agree to this:". It has the sections "What is uploaded", "Who sees it", "Where" and "Changing your mind", then "Details are in the privacy policy.", and offers "I agree" and "Not now, sign out". The Backend screen, opened from Home before agreeing, showed Firestore with "No documents.", so no users or families were stored; only the sign-in's Auth user existed.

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
- a sign-in on the Welcome as parent@example.com, through the link in the emailed message, with the consent not answered

**Steps** (31)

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

10. 👁 watched, 3.1 s after click at 159,643<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 159,643">

11. 👁 watched, click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 160,712">

12. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 160,712">

13. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 160,712">

14. after: click at 159,643<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,643">

15. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 136,390">

16. 👁 watched, click at 159,118<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 159,118">

17. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 159,118">

18. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 159,118">

19. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 159,118">

20. 👁 watched, 4.1 s after click at 159,118<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.1 s after click at 159,118">

21. 👁 watched, click at 160,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 160,712">

22. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 160,712">

23. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 160,712">

24. after: click at 136,390<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 136,390">

25. 👁 watched, 1.1 s after click at 194,390<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 194,390">

26. 👁 watched, click at 160,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 160,712">

27. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 160,712">

28. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 160,712">

29. after: click at 194,390<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 194,390">

30. 👁 watched, 1.1 s after click at 72,390<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 72,390">

31. 👁 watched, 2.1 s after click at 72,390<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after click at 72,390">

**The screen it ended on**, after: click at 72,390

<img src="final.png" width="512" alt="the consent after signing in: the final screen">
