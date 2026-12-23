# WatchTime · a feed moved back during a sleep ends it at the moved time

✅ **Holds.** After −5m twice and Done, Logged read "Food at 10:20 PM" (10 minutes before the clock's 10:30) over "Woke up too". Once Logged closed, Main's sleep edge button reads "Start sleep", and the screen reader reads it as "Start sleep · Awake since 10:20 PM", the moved time.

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

- a sleep started on the watch at 10:30 PM, its start moved back 20 minutes to 10:10 PM
- a food feed logged at 10:30 PM during that sleep, moved back 10 minutes to 10:20 PM

**Steps** (48)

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

7. 👁 watched, 0.7 s after click at 228,191<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.7 s after click at 228,191">

8. 👁 watched, 1.3 s after click at 228,191<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 228,191">

9. after: click at 228,191<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 228,191">

10. after: click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 155,324">

11. after: click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 155,324">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

13. after: click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 155,324">

14. 👁 watched, 0.6 s after click at 228,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 228,508">

15. 👁 watched, 1.1 s after click at 228,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 228,508">

16. 👁 watched, click at 227,271<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 227,271">

17. after: click at 228,508<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 228,508">

18. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.5 s after click at 227,484">

19. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.9 s after click at 227,484">

20. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.3 s after click at 227,484">

21. after: click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,484">

22. after: click at 695,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 695,712">

23. after: click at 572,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 572,712">

24. after: click at 695,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 695,712">

25. after: click at 227,494<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,494">

26. after: click at 825,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 825,712">

27. after: click at 227,380<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 227,380">

28. after: click at 155,324<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 155,324">

29. after: click at 155,324<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 155,324">

30. after: click at 155,324<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 155,324">

31. after: click at 155,324<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 155,324">

32. after: click at 228,508<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 228,508">

33. after: click at 825,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 825,712">

34. after: click at 825,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 825,712">

35. after: click at 825,712<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 825,712">

36. after: click at 825,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 825,712">

37. after: click at 825,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 825,712">

38. after: click at 227,271<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 227,271">

39. after: click at 227,484<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 227,484">

40. after: click at 825,712<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 825,712">

41. after: click at 825,712<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 825,712">

42. after: click at 155,324<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 155,324">

43. after: click at 155,324<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 155,324">

44. after: click at 228,508<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 228,508">

45. after: click at 825,712<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 825,712">

46. after: click at 825,712<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 825,712">

47. after: click at 825,712<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 825,712">

48. after: click at 825,712<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 825,712">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="a feed moved back during a sleep ends it at the moved time: the final screen">
