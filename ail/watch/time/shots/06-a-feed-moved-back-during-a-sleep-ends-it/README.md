# WatchTime · a feed moved back during a sleep ends it at the moved time

✅ **Holds.** After −5m twice and Done, Logged read "Food at 11:48 PM" (10 minutes before the 11:58 PM log) over "Woke up too". Once Logged closed, Main's sleep edge button reads "Start sleep" with the state "Awake since 11:48 PM", the moved time, and the Feed row reads "10m".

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

- a new watch with the clock stepped at 0.85 s a step
- a sleep started at 11:58 PM on the watch, its start moved back to 11:38 PM (20 minutes ago)
- a food feed logged at 11:58 PM during that sleep, moved back to 11:48 PM

**Steps** (56)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. 👁 watched, 0.6 s after click at 227,358<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,358">

5. 👁 watched, 1.1 s after click at 227,358<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,358">

6. 👁 watched, click at 75,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 75,712">

7. after: click at 227,358<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,358">

8. 👁 watched, 0.6 s after click at 240,191<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 240,191">

9. 👁 watched, 1.1 s after click at 240,191<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 240,191">

10. 👁 watched, 1.6 s after click at 240,191<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 240,191">

11. after: click at 240,191<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 240,191">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

13. after: click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 155,324">

14. after: click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 155,324">

15. after: click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 155,324">

16. after: scroll down at 227,400<br>
   <img src="step-16.png" width="512" alt="step 16: after: scroll down at 227,400">

17. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 227,508">

18. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 227,508">

19. 👁 watched, click at 227,271<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 227,271">

20. 👁 watched, 0.7 s after click at 227,271<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.7 s after click at 227,271">

21. 👁 watched, click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 227,484">

22. 👁 watched, 0.7 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.7 s after click at 227,484">

23. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.3 s after click at 227,484">

24. after: click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,508">

25. after: click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 840,712">

26. after: click at 572,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 572,712">

27. after: click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 840,712">

28. after: wait 0.5 s<br>
   <img src="step-28.png" width="512" alt="step 28: after: wait 0.5 s">

29. after: click at 227,358<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 227,358">

30. after: wait 0.3 s<br>
   <img src="step-30.png" width="512" alt="step 30: after: wait 0.3 s">

31. after: click at 155,324<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 155,324">

32. after: wait 0.3 s<br>
   <img src="step-32.png" width="512" alt="step 32: after: wait 0.3 s">

33. after: wait 0.3 s<br>
   <img src="step-33.png" width="512" alt="step 33: after: wait 0.3 s">

34. after: wait 0.3 s<br>
   <img src="step-34.png" width="512" alt="step 34: after: wait 0.3 s">

35. 👁 watched, 1.1 s after wait 0.3 s<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after wait 0.3 s">

36. 👁 watched, 2.1 s after wait 0.3 s<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after wait 0.3 s">

37. 👁 watched, 3.1 s after wait 0.3 s<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 3.1 s after wait 0.3 s">

38. 👁 watched, 4.1 s after wait 0.3 s<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 4.1 s after wait 0.3 s">

39. 👁 watched, 5.1 s after wait 0.3 s<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 5.1 s after wait 0.3 s">

40. 👁 watched, click at 951,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 951,712">

41. after: wait 0.3 s<br>
   <img src="step-41.png" width="512" alt="step 41: after: wait 0.3 s">

42. after: click at 951,712<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 951,712">

43. after: click at 951,712<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 951,712">

44. after: click at 951,712<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 951,712">

45. after: click at 951,712<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 951,712">

46. after: wait 0.3 s<br>
   <img src="step-46.png" width="512" alt="step 46: after: wait 0.3 s">

47. after: wait 0.3 s<br>
   <img src="step-47.png" width="512" alt="step 47: after: wait 0.3 s">

48. after: click at 227,336<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 227,336">

49. after: click at 951,712<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 951,712">

50. after: click at 155,324<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 155,324">

51. after: wait 0.3 s<br>
   <img src="step-51.png" width="512" alt="step 51: after: wait 0.3 s">

52. after: wait 0.3 s<br>
   <img src="step-52.png" width="512" alt="step 52: after: wait 0.3 s">

53. after: click at 951,712<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 951,712">

54. after: click at 951,712<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 951,712">

55. after: click at 951,712<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 951,712">

56. after: click at 951,712<br>
   <img src="step-56.png" width="512" alt="step 56: after: click at 951,712">

**The screen it ended on**, after: click at 951,712

<img src="final.png" width="512" alt="a feed moved back during a sleep ends it at the moved time: the final screen">
