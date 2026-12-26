# WatchTime · moving a sleep's start

✅ **Holds.** After tapping the time in Logged, −5m twice and Done, Logged read "Asleep at 11:38 AM", 10 minutes before the sleep's 11:48 AM start. Once Logged had closed, Main's title reads "Asleep 11m" with the clock at 11:49 and the reader saying "since 11:38 AM": the clock minutes since the moved start, the minute having turned from 11:48 to 11:49 meanwhile.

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

- a new watch with no earlier logs
- a sleep started on the watch at 11:48 AM, its start moved back 10 minutes to 11:38 AM

**Steps** (46)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.5 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.5 s after click at 227,494">

4. 👁 watched, 0.9 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.9 s after click at 227,494">

5. 👁 watched, 1.3 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.3 s after click at 227,494">

6. after: click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,494">

7. after: click at 841,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 841,712">

8. after: click at 572,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 572,712">

9. after: click at 841,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 841,712">

10. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,494">

11. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,494">

12. 👁 watched, click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 950,712">

13. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 950,712">

14. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 950,712">

15. after: click at 227,494<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,494">

16. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 950,712">

17. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 950,712">

18. after: click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 950,712">

19. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 155,324">

20. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 155,324">

21. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 155,324">

22. after: click at 155,324<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 155,324">

23. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 155,324">

24. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 155,324">

25. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 155,324">

26. after: click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 155,324">

27. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 227,508">

28. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 227,508">

29. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 227,508">

30. 👁 watched, click at 841,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 841,712">

31. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 841,712">

32. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 841,712">

33. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.1 s after click at 841,712">

34. 👁 watched, 4.1 s after click at 841,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 4.1 s after click at 841,712">

35. 👁 watched, 5.1 s after click at 841,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 5.1 s after click at 841,712">

36. 👁 watched, 6.1 s after click at 841,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 6.1 s after click at 841,712">

37. 👁 watched, 7.1 s after click at 841,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 7.1 s after click at 841,712">

38. 👁 watched, click at 841,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 841,712">

39. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 841,712">

40. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.1 s after click at 841,712">

41. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 3.1 s after click at 841,712">

42. 👁 watched, 4.1 s after click at 841,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 4.1 s after click at 841,712">

43. 👁 watched, 5.1 s after click at 841,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 5.1 s after click at 841,712">

44. 👁 watched, 6.1 s after click at 841,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 6.1 s after click at 841,712">

45. 👁 watched, 7.1 s after click at 841,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 7.1 s after click at 841,712">

46. 👁 watched, 8.1 s after click at 841,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 8.1 s after click at 841,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="moving a sleep's start: the final screen">
