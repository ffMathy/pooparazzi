# WatchTime · moving a running sleep's start from main

✅ **Holds.** Tapping Main's "Asleep 30m" title at 7:24 opened Time reading "Asleep" over 6:54 PM (the sleep's start). After one −5m tap it read "Asleep · −5m" over 6:49 PM, 35 minutes ago. Done went straight back to Main, whose title now reads "Asleep 35m" (spoken "Asleep, 35 minutes, since 6:49 PM") and whose sleep edge button reads "Woke up".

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

- a running sleep started on the watch at 7:24 PM, its start moved back to 6:54 PM (30 minutes ago) through Logged's Time, with Logged then left to close
- the simulator's clock in step mode (0.85 s a step), advanced with the "Wait one…" button

**Steps** (46)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: drag from 900,712 to 560,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: drag from 900,712 to 560,712">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

5. after: click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,494">

6. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 952,712">

7. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 952,712">

8. 👁 watched, click at 952,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 952,712">

9. after: click at 952,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 952,712">

10. after: click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 155,324">

11. after: click at 952,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 952,712">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

13. after: click at 952,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 952,712">

14. after: click at 952,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 952,712">

15. after: click at 952,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 952,712">

16. after: click at 952,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 952,712">

17. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 952,712">

18. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 952,712">

19. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 952,712">

20. 👁 watched, click at 952,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 952,712">

21. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 952,712">

22. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 952,712">

23. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 952,712">

24. 👁 watched, click at 952,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 952,712">

25. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 952,712">

26. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 952,712">

27. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 952,712">

28. 👁 watched, click at 952,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 952,712">

29. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 952,712">

30. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 952,712">

31. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.6 s after click at 952,712">

32. 👁 watched, click at 952,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 952,712">

33. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 952,712">

34. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 952,712">

35. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 952,712">

36. 👁 watched, click at 240,191<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 240,191">

37. 👁 watched, 0.6 s after click at 240,191<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 240,191">

38. 👁 watched, 1.1 s after click at 240,191<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 240,191">

39. 👁 watched, click at 952,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 952,712">

40. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 952,712">

41. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 952,712">

42. after: click at 952,712<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 952,712">

43. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 155,324">

44. 👁 watched, click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 227,508">

45. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after click at 227,508">

46. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after click at 227,508">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="moving a running sleep's start from main: the final screen">
