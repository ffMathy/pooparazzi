# WatchTime · moving a running sleep's start from main

✅ **Holds.** Tapping Main's "Asleep" title opened Time reading "Asleep" over the sleep's start, 7:16 AM; one tap on −5m made it "Asleep · −5m" over 7:11 AM. After Done, Main is back (not Logged) with the title "Asleep 36m" at 7:47, the clock minutes since the moved start of 7:11 AM (the clock turned from 7:46 to 7:47 during the steps, so 36m rather than 35m), and the sleep edge button reads "Woke up".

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

- a sleep started on the watch at 7:44 AM, its start then moved back to 7:16 AM through Time, so that it had started 30 minutes before the clock's 7:46
- the sleep's start moved from 7:16 AM to 7:11 AM by the scenario itself

**Steps** (40)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: drag from 900,712 to 560,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: drag from 900,712 to 560,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 840,712">

7. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 840,712">

8. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 840,712">

9. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 4.1 s after click at 840,712">

10. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 5.1 s after click at 840,712">

11. 👁 watched, click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 840,712">

12. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 840,712">

13. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 840,712">

14. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 840,712">

15. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 840,712">

16. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 5.1 s after click at 840,712">

17. 👁 watched, click at 245,191<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 245,191">

18. 👁 watched, 0.6 s after click at 245,191<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 245,191">

19. 👁 watched, 1.1 s after click at 245,191<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 245,191">

20. 👁 watched, 1.6 s after click at 245,191<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 245,191">

21. after: click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 840,712">

22. after: click at 155,324<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 155,324">

23. after: click at 155,324<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 155,324">

24. after: click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 155,324">

25. after: click at 155,324<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 155,324">

26. after: click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 155,324">

27. after: click at 155,324<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 155,324">

28. after: scroll down at 227,400<br>
   <img src="step-28.png" width="512" alt="step 28: after: scroll down at 227,400">

29. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 227,508">

30. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 227,508">

31. 👁 watched, click at 245,191<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 245,191">

32. 👁 watched, 0.6 s after click at 245,191<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 245,191">

33. 👁 watched, 1.1 s after click at 245,191<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 245,191">

34. 👁 watched, 1.6 s after click at 245,191<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 245,191">

35. after: click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 227,508">

36. after: click at 155,324<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 155,324">

37. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 227,508">

38. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 227,508">

39. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.6 s after click at 227,508">

40. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.1 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="moving a running sleep's start from main: the final screen">
