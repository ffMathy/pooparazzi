# Family · a family of one

✅ **Holds.** In Settings, the Family section under Account lists one row, "parent@example.com" with "You · Started the family". Below it are "Only you so far. Invite someone to share the log and the babies." and the "Invite someone" button. The Baby section follows directly, with no "Leave family" on screen or in the screen reader list between them.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a family of one
Given a phone signed in as "parent@example.com", alone in its family
When the parent opens Settings
Then a Family section under Account lists "parent@example.com" with "You · Started the family"
And it says "Only you so far. Invite someone to share the log and the babies.", with "Invite someone" and no "Leave family"
```

**Test data**

- typed “parent@example.com”
- a fresh US phone with backup on, signed in as parent@example.com through the emailed sign-in link, with backup consent agreed
- a new family with parent@example.com as its only member; no baby added (skipped)

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 604,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 604,712">

3. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.6 s after click at 359,712">

4. 👁 watched, type “parent@example.com” at 159,588<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, type “parent@example.com” at 159,588">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. 👁 watched, 1.1 s after click at 159,643<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 159,643">

7. 👁 watched, 2.1 s after click at 159,643<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 159,643">

8. 👁 watched, click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 160,712">

9. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 160,712">

10. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 160,712">

11. after: click at 159,643<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,643">

12. 👁 watched, 1.1 s after click at 136,390<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 136,390">

13. 👁 watched, click at 159,118<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 159,118">

14. 👁 watched, 1.1 s after click at 159,118<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,118">

15. 👁 watched, 2.1 s after click at 159,118<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 159,118">

16. 👁 watched, 3.1 s after click at 159,118<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 159,118">

17. 👁 watched, click at 159,554<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 159,554">

18. 👁 watched, 1.1 s after click at 159,554<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 159,554">

19. 👁 watched, 2.1 s after click at 159,554<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 159,554">

20. 👁 watched, 3.1 s after click at 159,554<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after click at 159,554">

21. 👁 watched, click at 159,429<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 159,429">

22. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 159,429">

23. 👁 watched, 2.1 s after click at 159,429<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 159,429">

24. 👁 watched, click at 288,23<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 288,23">

25. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 288,23">

26. 👁 watched, 2.1 s after click at 288,23<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 288,23">

27. 👁 watched, click at 289,26<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 289,26">

28. 👁 watched, 1.1 s after click at 289,26<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 289,26">

29. 👁 watched, 2.1 s after click at 289,26<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 289,26">

30. 👁 watched, 3.1 s after click at 289,26<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.1 s after click at 289,26">

**The screen it ended on**, after: click at 136,390

<img src="final.png" width="512" alt="a family of one: the final screen">
