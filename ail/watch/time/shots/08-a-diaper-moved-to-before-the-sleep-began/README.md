# WatchTime · a diaper moved to before the sleep began leaves it running

✅ **Holds.** Logged for the plain diaper read "Diaper at 9:13 PM" with "Woke up too". After −5m twice and Done it read "Diaper at 9:03 PM", 10 minutes earlier, and "Woke up too" was gone. Once Logged closed, Main's title reads "Asleep 5m" (asleep since 9:08 PM), the sleep edge button reads "Woke up", and the Diaper row reads 10m, at 9:03 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper moved to before the sleep began leaves it running
Given a sleep that started 5 minutes ago, and Logged for a plain diaper change logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done
Then Logged reads "Diaper at" the time 10 minutes ago, and "Woke up too" is gone
And once Logged has closed, Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), and the sleep edge button "Woke up"
```

**Test data**

- a running sleep started at 9:08 PM, 5 minutes before the diaper was logged (left running by an earlier scenario)
- a plain diaper change logged on the watch at 9:13 PM, then moved to 9:03 PM

**Steps** (31)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.5 s">

3. after: wait 0.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 0.5 s">

4. after: wait 0.3 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.3 s">

5. after: wait 0.3 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.3 s">

6. after: wait 0.3 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.3 s">

7. after: wait 0.3 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 0.3 s">

8. after: wait 0.3 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.3 s">

9. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after wait 1 s">

10. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after wait 1 s">

11. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after wait 1 s">

12. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.1 s after wait 1 s">

13. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 5.1 s after wait 1 s">

14. 👁 watched, 6.1 s after wait 1 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 6.1 s after wait 1 s">

15. 👁 watched, click at 825,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 825,712">

16. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 825,712">

17. 👁 watched, click at 825,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 825,712">

18. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 825,712">

19. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 825,712">

20. after: wait 1 s<br>
   <img src="step-20.png" width="512" alt="step 20: after: wait 1 s">

21. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 825,712">

22. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 825,712">

23. after: click at 825,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 825,712">

24. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 825,712">

25. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 825,712">

26. after: click at 825,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 825,712">

27. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 825,712">

28. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 825,712">

29. after: click at 825,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 825,712">

30. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 825,712">

31. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 825,712">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="a diaper moved to before the sleep began leaves it running: the final screen">
