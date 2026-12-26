# WatchTime · moving a running sleep's start from main

✅ **Holds.** Tapping Main's "Asleep" title opened Time reading "Asleep" over 8:23 PM (the start, 30 minutes before 8:53). After −5m it read "Asleep · −5m" over 8:18 PM, 35 minutes ago. After Done, Main was back at 8:53 with the title "Asleep 35m" and the sleep edge button "Woke up"; it turned to "Asleep 36m" when the clock reached 8:54.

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

- a sleep started on the watch at 8:52 PM, its start moved back to 8:23 PM through Time so that it had run 30 minutes at 8:53 PM, with Logged closed

**Steps** (34)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: drag from 900,712 to 560,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: drag from 900,712 to 560,712">

4. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,494">

5. 👁 watched, 2.4 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.4 s after click at 227,494">

6. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 3.1 s after click at 227,494">

7. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 4.1 s after click at 227,494">

8. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 5.1 s after click at 227,494">

9. 👁 watched, 6.1 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 6.1 s after click at 227,494">

10. 👁 watched, 7.1 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 7.1 s after click at 227,494">

11. 👁 watched, click at 228,191<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 228,191">

12. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 228,191">

13. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 228,191">

14. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 228,191">

15. after: click at 227,494<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,494">

16. after: click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 155,324">

17. after: click at 155,324<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 155,324">

18. after: click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 155,324">

19. after: click at 155,324<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 155,324">

20. after: click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 155,324">

21. after: click at 155,324<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 155,324">

22. after: scroll down at 227,400<br>
   <img src="step-22.png" width="512" alt="step 22: after: scroll down at 227,400">

23. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 227,508">

24. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 227,508">

25. 👁 watched, click at 228,191<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 228,191">

26. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 228,191">

27. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 228,191">

28. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.6 s after click at 228,191">

29. after: click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 227,508">

30. after: click at 155,324<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 155,324">

31. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 227,508">

32. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 227,508">

33. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 227,508">

34. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.1 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="moving a running sleep's start from main: the final screen">
