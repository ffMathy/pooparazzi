# Watch · main after waking up

✅ **Holds.** After Woke up at 11:16 PM (Slept 10m), Main's sleep edge button reads "Start sleep" over the history icon and "just now", with the spoken state "Awake since 11:16 PM", the wake-up's time. The title line is empty: only the system time 11:16 is above the Feed row, and the screen reader lists no title.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main after waking up
Given a sleep that started 10 minutes ago and has just ended with Woke up
When the parent is back on Main
Then the sleep edge button reads "Start sleep" over how long awake in clock minutes ("just now" within the wake-up's minute), in the state "Awake since" the wake-up's time
And the title line says nothing
```

**Test data**

- a fresh watch with no feeds or diapers logged
- a sleep started at 11:06 PM (set 10 minutes back with -5m twice) and ended with Woke up at 11:16 PM

**Steps** (53)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 227,358<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,358">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 952,712">

8. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 952,712">

9. 👁 watched, click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 840,712">

10. after: click at 952,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 952,712">

11. after: drag from 900,712 to 560,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: drag from 900,712 to 560,712">

12. after: click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 840,712">

13. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 227,494">

14. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 227,494">

15. 👁 watched, click at 952,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 952,712">

16. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 952,712">

17. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 952,712">

18. 👁 watched, click at 227,358<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 227,358">

19. 👁 watched, 0.6 s after click at 227,358<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 227,358">

20. 👁 watched, 1.1 s after click at 227,358<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 227,358">

21. 👁 watched, click at 155,324<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 155,324">

22. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 155,324">

23. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 155,324">

24. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 155,324">

25. after: click at 227,494<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,494">

26. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 155,324">

27. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 155,324">

28. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.6 s after click at 155,324">

29. after: click at 155,324<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 155,324">

30. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 227,508">

31. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 227,508">

32. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.6 s after click at 227,508">

33. 👁 watched, click at 952,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 952,712">

34. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 952,712">

35. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 952,712">

36. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.6 s after click at 952,712">

37. 👁 watched, click at 227,250<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 227,250">

38. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 227,250">

39. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 227,250">

40. 👁 watched, 1.6 s after click at 227,250<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.6 s after click at 227,250">

41. 👁 watched, click at 227,478<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 227,478">

42. 👁 watched, 0.6 s after click at 227,478<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 227,478">

43. 👁 watched, 1.1 s after click at 227,478<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 227,478">

44. 👁 watched, 1.6 s after click at 227,478<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 227,478">

45. 👁 watched, click at 952,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 952,712">

46. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 952,712">

47. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 952,712">

48. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.6 s after click at 952,712">

49. 👁 watched, click at 227,236<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 227,236">

50. 👁 watched, 0.6 s after click at 227,236<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 227,236">

51. 👁 watched, 1.1 s after click at 227,236<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 227,236">

52. 👁 watched, 1.6 s after click at 227,236<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.6 s after click at 227,236">

53. 👁 watched, 2.1 s after click at 227,236<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 2.1 s after click at 227,236">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="main after waking up: the final screen">
