# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After one tap on Undo on the "Woke up at 6:48 PM, Slept 10m" Logged, Main is back with the sleep running again: the title reads "Asleep 10m" (spoken "Asleep, 10 minutes, since 6:38 PM", clock 6:48) and the sleep edge button reads "Woke up" with 10m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 6:48 PM, its start moved back 10 minutes to 6:38 PM on Time
- that sleep ended with Woke up at 6:48 PM (Slept 10m), then undone

**Steps** (37)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,494">

3. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,494">

4. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 227,494">

5. 👁 watched, wait 0.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, wait 0.5 s">

6. after: click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,494">

7. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,382">

8. 👁 watched, 1.1 s after click at 227,382<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,382">

9. 👁 watched, wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, wait 1 s">

10. after: click at 227,382<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,382">

11. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 155,324">

12. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 155,324">

13. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 155,324">

14. after: click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 155,324">

15. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 227,508">

16. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 227,508">

17. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 227,508">

18. 👁 watched, wait 1 s<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, wait 1 s">

19. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after wait 1 s">

20. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after wait 1 s">

21. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.1 s after wait 1 s">

22. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 4.1 s after wait 1 s">

23. 👁 watched, click at 227,155<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 227,155">

24. 👁 watched, 1.1 s after click at 227,155<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 227,155">

25. 👁 watched, click at 227,155<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 227,155">

26. 👁 watched, 1.1 s after click at 227,155<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 227,155">

27. 👁 watched, click at 227,490<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 227,490">

28. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 227,490">

29. 👁 watched, click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 950,712">

30. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 950,712">

31. 👁 watched, click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 227,508">

32. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 227,508">

33. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 227,508">

34. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 3.1 s after click at 227,508">

35. 👁 watched, click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 950,712">

36. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 950,712">

37. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 950,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
