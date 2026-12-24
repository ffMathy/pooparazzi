# WatchTime · moving a running sleep's start from main

✅ **Holds.** Tapping Main's "Asleep" title opened Time reading "Asleep" over the start, 12:16 PM; after −5m it read "Asleep · −5m" over 12:11 PM. After Done, Main is back with the title "Asleep 36m" at 12:47, the clock minutes since the moved start 12:11 PM (the clock had turned a minute since the sleep read 30m at 12:46), and the sleep edge button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a running sleep's start from main
Given a sleep that started 30 minutes ago on the watch, its Logged long closed
When the parent taps Main's "Asleep" title, taps −5m and Done
Then Time read "Asleep" over the sleep's start, then "Asleep · −5m" over the time 35 minutes ago
And Main is back with the title "Asleep" and the clock minutes since the moved start ("Asleep 35m" right then), and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 12:44 PM, its start moved back in Time to 12:16 PM so that it was 30 minutes old at 12:46 PM, with Logged closed

**Steps** (36)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: drag from 900,712 to 560,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: drag from 900,712 to 560,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 950,712">

6. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 950,712">

7. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 950,712">

8. 👁 watched, click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 840,712">

9. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 840,712">

10. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 840,712">

11. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 840,712">

12. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.1 s after click at 840,712">

13. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 5.1 s after click at 840,712">

14. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 6.1 s after click at 840,712">

15. 👁 watched, click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 840,712">

16. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 840,712">

17. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 840,712">

18. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 840,712">

19. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 840,712">

20. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after click at 840,712">

21. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 6.1 s after click at 840,712">

22. 👁 watched, click at 228,191<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 228,191">

23. after: click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 950,712">

24. after: click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 155,324">

25. after: click at 155,324<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 155,324">

26. after: click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 155,324">

27. after: click at 155,324<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 155,324">

28. after: click at 155,324<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 155,324">

29. after: scroll up at 227,400<br>
   <img src="step-29.png" width="512" alt="step 29: after: scroll up at 227,400">

30. after: click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 227,508">

31. after: click at 228,191<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 228,191">

32. after: click at 155,324<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 155,324">

33. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 227,508">

34. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,508">

35. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 227,508">

36. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="moving a running sleep's start from main: the final screen">
