# WatchLogged · undoing a wake-up resumes the sleep

✅ **Holds.** After tapping Undo on the wake-up's Logged ("Woke up at 3:29 AM", slept 10m), Undone showed and then Main came back with the sleep running again: at 3:29 the title reads "Asleep 10m" (since 3:19 AM) and the sleep edge button reads "Woke up" with 10m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 3:29 AM, its start moved back 10 minutes to 3:19 AM on Time
- that sleep ended with Woke up at 3:29 AM, then undone

**Steps** (29)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.7 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.7 s">

3. after: wait 0.3 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 0.3 s">

4. after: wait 0.3 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.3 s">

5. after: wait 0.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.5 s">

6. after: wait 0.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.5 s">

7. after: wait 0.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 0.5 s">

8. after: wait 0.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.5 s">

9. after: wait 0.3 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.3 s">

10. after: wait 0.3 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.3 s">

11. after: wait 0.3 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 0.3 s">

12. after: wait 0.3 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.3 s">

13. 👁 watched, 0.6 s after wait 0.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after wait 0.5 s">

14. 👁 watched, 1.1 s after wait 0.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after wait 0.5 s">

15. 👁 watched, 1.6 s after wait 0.5 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after wait 0.5 s">

16. 👁 watched, 2.1 s after wait 0.5 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after wait 0.5 s">

17. 👁 watched, 2.5 s after wait 0.5 s<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.5 s after wait 0.5 s">

18. 👁 watched, 3 s after wait 0.5 s<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3 s after wait 0.5 s">

19. 👁 watched, 3.5 s after wait 0.5 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.5 s after wait 0.5 s">

20. 👁 watched, click at 716,350<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 716,350">

21. 👁 watched, 0.6 s after click at 716,350<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 716,350">

22. 👁 watched, 1.1 s after click at 716,350<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 716,350">

23. 👁 watched, click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 950,712">

24. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 950,712">

25. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 950,712">

26. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 950,712">

27. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 950,712">

28. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.6 s after click at 950,712">

29. 👁 watched, 3.1 s after click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 3.1 s after click at 950,712">

**The screen it ended on**, after: wait 0.5 s

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
