# WatchLogged · a log within a minute of falling asleep cancels the sleep

✅ **Holds.** With a sleep started seconds earlier at 7:09 PM and its Logged closed, saving a plain diaper showed Logged reading "Diaper at 7:09 PM" over "Sleep cancelled too" (on the watched screens). After Logged closed by itself, Main at 7:09 shows the sleep edge button reading only "Start sleep", with no "Awake since" state; the screen reader also reads just "Start sleep · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a log within a minute of falling asleep cancels the sleep
Given a sleep started a few seconds ago, its Logged closed
When the parent logs a plain diaper change
Then Logged reads "Diaper at" the time now over "Sleep cancelled too"
And once Logged has closed, the sleep edge button reads "Start sleep" with no state
```

**Test data**

- a fresh install with no logs, first run and tour skipped, with the watch joined to the phone
- a sleep started on the watch at 7:09 PM, less than a minute before the diaper
- a plain diaper change (neither Pee nor Poop chosen) saved on the watch at 7:09 PM

**Steps** (38)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: click at 957,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,453">

4. after: click at 356,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 356,712">

5. after: click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,429">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 951,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 951,712">

8. after: click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,494">

9. after: let 6 s pass<br>
   <img src="step-09.png" width="512" alt="step 9: after: let 6 s pass">

10. after: click at 227,376<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,376">

11. after: click at 841,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 841,712">

12. after: click at 494,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 494,712">

13. after: click at 356,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 356,712">

14. after: click at 160,429<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 160,429">

15. after: click at 288,23<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 288,23">

16. after: click at 680,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 680,712">

17. after: click at 951,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 951,712">

18. after: click at 841,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 841,712">

19. after: click at 955,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 955,712">

20. after: click at 955,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 955,712">

21. after: click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 950,712">

22. after: click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 950,712">

23. after: click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 950,712">

24. after: click at 494,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 494,712">

25. after: click at 356,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 356,712">

26. after: click at 160,429<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 160,429">

27. after: click at 288,23<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 288,23">

28. after: click at 951,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 951,712">

29. after: click at 227,494<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 227,494">

30. after: click at 227,250<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 227,250">

31. after: click at 75,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 75,712">

32. after: click at 227,376<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 227,376">

33. 👁 watched, 0.6 s after click at 227,496<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 227,496">

34. 👁 watched, 1.1 s after click at 227,496<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,496">

35. 👁 watched, 1.6 s after click at 227,496<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 227,496">

36. 👁 watched, 2.1 s after click at 227,496<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 227,496">

37. 👁 watched, 2.6 s after click at 227,496<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.6 s after click at 227,496">

38. 👁 watched, 3.1 s after click at 227,496<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.1 s after click at 227,496">

**The screen it ended on**, after: click at 227,496

<img src="final.png" width="512" alt="a log within a minute of falling asleep cancels the sleep: the final screen">
