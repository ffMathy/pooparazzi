# RepeatDiaper · the same diaper again within five seconds

❌ **Does not hold.** The notice part holds. On the retry the card read "Pee" over "Already logged at 11:16 PM", and about two seconds later it was gone with Today back in its place. But Today now shows "0 feeds, 2 pee, 0 poop, &lt;1m sleep", and the scenario says it should still count 1 pee. In the first try the first Pee save made Today read 1 pee. A second Pee save from the Diaper sheet a few clock steps later (about 2 s of app time, well under 5 s) was counted as a new diaper: Today went to 2 pee. The spec says two same-kind diapers less than 5 s apart are one, with only the first kept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same diaper again within five seconds
Given a pee saved from the Diaper sheet a moment ago
When the parent saves a pee again, within five seconds of the first
Then the notice reads "Pee" over "Already logged at" the first change's time
And two seconds later the notice is gone, and Today is back in its place, still counting 1 pee
```

**Test data**

- a fresh US install, onboarding skipped, stepped clock
- a Pee saved from the Diaper sheet at 11:16 PM, then a second Pee saved a few steps later (both counted, Today 2 pee)
- a third Pee save, which showed the 'Already logged at 11:16 PM' notice

**Steps** (32)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,22">

6. after: click at 233,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,553">

7. after: click at 87,565<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 87,565">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

9. after: wait 0.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.5 s">

10. after: click at 787,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 787,712">

11. after: click at 363,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 363,712">

12. after: click at 787,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 787,712">

13. after: click at 160,429<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,429">

14. after: click at 918,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 918,712">

15. after: click at 918,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 918,712">

16. after: click at 918,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 918,712">

17. after: click at 918,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 918,712">

18. after: click at 918,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 918,712">

19. after: click at 918,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 918,712">

20. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 233,647">

21. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 233,647">

22. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after click at 233,647">

23. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 233,647">

24. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.6 s after click at 233,647">

25. 👁 watched, click at 918,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 918,712">

26. after: click at 233,647<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 233,647">

27. after: click at 918,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 918,712">

28. after: click at 918,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 918,712">

29. 👁 watched, 0.6 s after click at 918,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 918,712">

30. 👁 watched, 1.1 s after click at 918,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 918,712">

31. 👁 watched, 1.6 s after click at 918,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.6 s after click at 918,712">

32. 👁 watched, 2.1 s after click at 918,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 918,712">

**The screen it ended on**, after: click at 918,712

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
