# WatchTime · a diaper moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice (Time read "Diaper · −10m") and Done, Logged read "Diaper at 4:15 AM", 10 minutes before the 4:25 AM log, and "Woke up too" was gone. Once Logged had closed, Main's title reads "Asleep 8m" at 4:27, the clock minutes since the sleep's start at 4:19 AM, the Diaper row reads 12m (at 4:15 AM), and the sleep edge button reads "Woke up", so the sleep is still running.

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

- a new watch with a sleep started at 4:24 AM, its start moved back 5 minutes to 4:19 AM
- a plain diaper change logged at 4:25 AM during that sleep, moved back 10 minutes to 4:15 AM

**Steps** (35)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 248,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 248,382">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 228,191<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 228,191">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,508">

9. after: click at 227,376<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,376">

10. after: click at 841,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 841,712">

11. after: click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,494">

12. after: click at 952,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 952,712">

13. after: click at 248,360<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 248,360">

14. after: click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 155,324">

15. after: wait 0.3 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 0.3 s">

16. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 841,712">

17. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 841,712">

18. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 841,712">

19. 👁 watched, 4.1 s after click at 841,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 841,712">

20. 👁 watched, 5.1 s after click at 841,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after click at 841,712">

21. 👁 watched, 6.1 s after click at 841,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 6.1 s after click at 841,712">

22. 👁 watched, 7.1 s after click at 841,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 7.1 s after click at 841,712">

23. 👁 watched, click at 841,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 841,712">

24. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 841,712">

25. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 841,712">

26. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 841,712">

27. 👁 watched, 4.1 s after click at 841,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 4.1 s after click at 841,712">

28. 👁 watched, 5.1 s after click at 841,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 5.1 s after click at 841,712">

29. 👁 watched, 6.1 s after click at 841,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 6.1 s after click at 841,712">

30. 👁 watched, 7.1 s after click at 841,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 7.1 s after click at 841,712">

31. 👁 watched, wait 1 s<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, wait 1 s">

32. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.6 s after wait 1 s">

33. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 5.1 s after wait 1 s">

34. 👁 watched, 7.6 s after wait 1 s<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 7.6 s after wait 1 s">

35. 👁 watched, 10.1 s after wait 1 s<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 10.1 s after wait 1 s">

**The screen it ended on**, after: click at 841,712

<img src="final.png" width="512" alt="a diaper moved to before the sleep began leaves it running: the final screen">
