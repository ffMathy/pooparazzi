# WatchTime · a feed moved back during a sleep ends it at the moved time

✅ **Holds.** After −5m twice and Done, Logged read "Food at 7:03 PM" (10 minutes before the 7:13 PM log) over "Woke up too". Once Logged closed, Main's sleep edge button reads "Start sleep" with the state "Awake since 7:03 PM", the moved time, and the Feed row says the last feed was at 7:03 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed moved back during a sleep ends it at the moved time
Given a sleep that started 20 minutes ago, and Logged for a food feed logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done, and Logged closes
Then Logged read "Food at" the time 10 minutes ago over "Woke up too"
And Main's sleep edge button reads "Start sleep", in the state "Awake since" the moved time
```

**Test data**

- a sleep started on the watch at 7:12 PM, its start moved back 20 minutes to 6:52 PM through Main's "Asleep" title
- a food feed logged at 7:13 PM during that sleep, moved back 10 minutes to 7:03 PM

**Steps** (41)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: scroll down at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: scroll down at 840,712">

5. after: click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 840,712">

6. after: drag from 900,712 to 560,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: drag from 900,712 to 560,712">

7. after: click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,494">

8. after: wait 5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 5 s">

9. 👁 watched, 0.6 s after click at 245,191<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 245,191">

10. 👁 watched, 1.1 s after click at 245,191<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 245,191">

11. 👁 watched, 1.6 s after click at 245,191<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 245,191">

12. 👁 watched, click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 155,324">

13. after: click at 245,191<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 245,191">

14. after: click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 155,324">

15. after: click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 155,324">

16. after: click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 155,324">

17. after: click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,508">

18. after: click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 840,712">

19. after: click at 227,271<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,271">

20. after: click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,484">

21. after: click at 954,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 954,712">

22. after: click at 227,360<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,360">

23. after: click at 155,324<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 155,324">

24. after: click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 155,324">

25. after: wait 0.5 s<br>
   <img src="step-25.png" width="512" alt="step 25: after: wait 0.5 s">

26. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 840,712">

27. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 840,712">

28. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 3.1 s after click at 840,712">

29. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 4.1 s after click at 840,712">

30. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 5.1 s after click at 840,712">

31. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 6.1 s after click at 840,712">

32. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 7.1 s after click at 840,712">

33. 👁 watched, click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 840,712">

34. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 840,712">

35. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after click at 840,712">

36. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.1 s after click at 840,712">

37. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 4.1 s after click at 840,712">

38. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 5.1 s after click at 840,712">

39. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 6.1 s after click at 840,712">

40. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 7.1 s after click at 840,712">

41. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="a feed moved back during a sleep ends it at the moved time: the final screen">
