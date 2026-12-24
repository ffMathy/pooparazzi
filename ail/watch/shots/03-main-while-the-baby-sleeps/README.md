# Watch · main while the baby sleeps

✅ **Holds.** With a sleep since 9:41 PM, Main at 9:51 read "Asleep 10m" and the edge button read "Woke up" over the history icon and 10m. Once the minute turned to 9:52, the title reads "Asleep 11m", spoken "Asleep, 11 minutes, since 9:41 PM". The button reads "Woke up" over the history icon and "11m", spoken "Woke up, end sleep", in the state "Asleep since 9:41 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main while the baby sleeps
Given a sleep that started 10 minutes ago
When the parent is on Main
Then the title line reads "Asleep" and how long in clock minutes since the start ("Asleep 10m" right then, "Asleep 11m" once the minute turns), spoken "Asleep," that duration ", since" the sleep's start
And the sleep edge button reads "Woke up" over that duration after the history icon, spoken "Woke up, end sleep", in the state "Asleep since" the sleep's start
```

**Test data**

- a running sleep started on the watch at 9:49 PM, its start changed to 9:41 PM on the joined phone so that it was 10 minutes old at 9:51 PM
- a leftover running sleep from 9:47 PM, made in an earlier try and deleted in the phone's History

**Steps** (50)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: click at 227,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,382">

4. after: click at 76,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 76,712">

5. after: click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 840,712">

6. after: drag from 900,712 to 600,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: drag from 900,712 to 600,712">

7. after: click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,494">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 952,712">

10. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 952,712">

11. 👁 watched, 3.1 s after click at 952,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 952,712">

12. 👁 watched, click at 226,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 226,712">

13. 👁 watched, 1.1 s after click at 226,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 226,712">

14. 👁 watched, click at 226,517<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 226,517">

15. 👁 watched, 1.1 s after click at 226,517<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 226,517">

16. 👁 watched, 2.1 s after click at 226,517<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 226,517">

17. 👁 watched, click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 840,712">

18. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 840,712">

19. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 840,712">

20. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after click at 840,712">

21. 👁 watched, click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 840,712">

22. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 840,712">

23. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 840,712">

24. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 840,712">

25. 👁 watched, click at 227,494<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 227,494">

26. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 227,494">

27. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 227,494">

28. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.6 s after click at 227,494">

29. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 227,494">

30. 👁 watched, 2.6 s after click at 227,494<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.6 s after click at 227,494">

31. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.1 s after click at 227,494">

32. after: click at 952,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 952,712">

33. after: click at 494,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 494,712">

34. after: click at 160,131<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 160,131">

35. after: wait 1.5 s<br>
   <img src="step-35.png" width="512" alt="step 35: after: wait 1.5 s">

36. after: wait 1.5 s<br>
   <img src="step-36.png" width="512" alt="step 36: after: wait 1.5 s">

37. after: click at 160,346<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 160,346">

38. after: click at 263,59<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 263,59">

39. after: click at 160,298<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 160,298">

40. after: click at 52,234<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 52,234">

41. after: click at 124,234<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 124,234">

42. after: click at 124,234<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 124,234">

43. after: click at 124,234<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 124,234">

44. after: click at 234,615<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 234,615">

45. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 912,712">

46. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 2.1 s after click at 912,712">

47. 👁 watched, wait 15 s<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, wait 15 s">

48. 👁 watched, 3.1 s after wait 15 s<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 3.1 s after wait 15 s">

49. 👁 watched, 6.1 s after wait 15 s<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 6.1 s after wait 15 s">

50. 👁 watched, 9.1 s after wait 15 s<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 9.1 s after wait 15 s">

**The screen it ended on**, after: click at 912,712

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
