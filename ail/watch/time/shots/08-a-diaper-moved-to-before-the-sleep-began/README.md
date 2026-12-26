# WatchTime · a diaper moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Diaper at 11:36 AM" (10 minutes before the logged 11:46 AM) and "Woke up too" was gone. Once Logged closed, Main's title reads "Asleep 7m" at 11:47, the clock minutes since the sleep's start at 11:40 AM, which is unchanged, and the sleep edge button reads "Woke up". The Diaper row reads 11m, matching the moved time.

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

- a sleep started on the watch, its start moved back 5 minutes to 11:40 AM
- a plain diaper change logged at 11:46 AM during that sleep, then moved back to 11:36 AM

**Steps** (39)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,494">

4. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,494">

5. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,494">

6. after: click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,494">

7. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 228,191">

8. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 228,191">

9. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 228,191">

10. after: click at 228,191<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 228,191">

11. after: click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 155,324">

12. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 227,508">

13. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,508">

14. 👁 watched, click at 227,376<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 227,376">

15. 👁 watched, 0.6 s after click at 227,376<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 227,376">

16. 👁 watched, click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 840,712">

17. after: click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,508">

18. after: click at 227,494<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,494">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. after: click at 155,324<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 155,324">

22. after: click at 155,324<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 155,324">

23. after: click at 227,508<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,508">

24. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 840,712">

25. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 840,712">

26. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 840,712">

27. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 4.1 s after click at 840,712">

28. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 5.1 s after click at 840,712">

29. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 6.1 s after click at 840,712">

30. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 7.1 s after click at 840,712">

31. 👁 watched, click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 840,712">

32. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 840,712">

33. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 840,712">

34. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 3.1 s after click at 840,712">

35. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 4.1 s after click at 840,712">

36. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 5.1 s after click at 840,712">

37. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 6.1 s after click at 840,712">

38. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 7.1 s after click at 840,712">

39. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="a diaper moved to before the sleep began leaves it running: the final screen">
