# WatchTime · moving a sleep's start

✅ **Holds.** After tapping Logged's time, −5m twice and Done, Logged read "Asleep at 3:36 PM" with the clock at 3:46, which is 10 minutes ago. Once Logged closed, Main's title reads "Asleep 10m" (spoken "Asleep, 10 minutes, since 3:36 PM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a sleep's start
Given Logged for a sleep started just now, after its first second
When the parent taps its time, taps −5m twice and Done
Then Logged reads "Asleep at" the time 10 minutes ago
And once Logged has closed, Main's title reads "Asleep" and the clock minutes since the moved start ("Asleep 10m" right then)
```

**Test data**

- a sleep started on the watch at 3:46 PM, its start moved back to 3:36 PM
- an earlier sleep of under a minute, cancelled with Woke up (nothing logged)

**Steps** (55)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. after: click at 957,498<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 957,498">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 912,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 912,712">

8. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 912,712">

9. 👁 watched, click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 227,494">

10. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,494">

11. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,494">

12. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 227,494">

13. after: click at 359,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 359,712">

14. after: click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 840,712">

15. 👁 watched, 0.6 s after click at 227,490<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 227,490">

16. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 227,490">

17. 👁 watched, click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 950,712">

18. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 950,712">

19. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 950,712">

20. 👁 watched, click at 227,236<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 227,236">

21. 👁 watched, 0.6 s after click at 227,236<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 227,236">

22. 👁 watched, 1.1 s after click at 227,236<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 227,236">

23. 👁 watched, click at 227,490<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 227,490">

24. 👁 watched, 0.6 s after click at 227,490<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 227,490">

25. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 227,490">

26. 👁 watched, click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 950,712">

27. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 950,712">

28. 👁 watched, click at 227,382<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 227,382">

29. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 227,382">

30. 👁 watched, 1.1 s after click at 227,382<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 227,382">

31. 👁 watched, click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 950,712">

32. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 950,712">

33. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 950,712">

34. after: click at 227,490<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 227,490">

35. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 155,324">

36. 👁 watched, click at 155,324<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 155,324">

37. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 155,324">

38. 👁 watched, click at 227,508<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 227,508">

39. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 227,508">

40. 👁 watched, click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 950,712">

41. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 950,712">

42. 👁 watched, click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 950,712">

43. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 950,712">

44. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 950,712">

45. after: click at 155,324<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 155,324">

46. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 950,712">

47. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 950,712">

48. after: click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 950,712">

49. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 950,712">

50. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 950,712">

51. after: click at 950,712<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 950,712">

52. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.6 s after click at 950,712">

53. 👁 watched, click at 950,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 950,712">

54. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.6 s after click at 950,712">

55. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.1 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="moving a sleep's start: the final screen">
