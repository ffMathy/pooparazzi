# AddPastEntry · every kind of past diaper is listed by its kind

✅ **Holds.** History on "Yesterday · Thu 24 Dec" lists "Pee + poop" 12:00 PM first and "Diaper" 11:00 AM below it: both kinds are named as the scenario says, newest first, each with its time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: every kind of past diaper is listed by its kind
Given past diapers yesterday: one with nothing ticked at 11:00 AM and one with Pee and Poop at 12:00 PM
Then yesterday lists "Pee + poop" and "Diaper", newest first, each with its time
```

**Test data**

- a clean US install with onboarding skipped
- a past diaper yesterday at 11:00 AM with nothing ticked
- a past diaper yesterday at 12:00 PM with Pee and Poop ticked

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 4.1 s after click at 359,712">

3. 👁 watched, click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,429">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 288,23">

6. 👁 watched, click at 204,26<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 204,26">

7. after: click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 288,23">

8. after: click at 243,654<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 243,654">

9. after: click at 253,125<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 253,125">

10. after: click at 259,171<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 259,171">

11. after: click at 237,256<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 237,256">

12. after: click at 158,225<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 158,225">

13. after: click at 252,50<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 252,50">

14. after: click at 182,66<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 182,66">

15. after: click at 159,151<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,151">

16. after: click at 250,377<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 250,377">

17. after: click at 233,614<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 233,614">

18. after: click at 243,654<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 243,654">

19. after: click at 253,125<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 253,125">

20. after: click at 259,171<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 259,171">

21. after: click at 237,256<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 237,256">

22. after: click at 158,225<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 158,225">

23. after: click at 159,151<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 159,151">

24. after: click at 159,151<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 159,151">

25. after: click at 250,377<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 250,377">

26. after: click at 87,362<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 87,362">

27. after: click at 232,362<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 232,362">

28. after: wait 1.5 s<br>
   <img src="step-28.png" width="512" alt="step 28: after: wait 1.5 s">

**The screen it ended on**, after: click at 36,78

<img src="final.png" width="512" alt="every kind of past diaper is listed by its kind: the final screen">
