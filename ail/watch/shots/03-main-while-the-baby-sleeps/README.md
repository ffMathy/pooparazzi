# Watch · main while the baby sleeps

✅ **Holds.** With a sleep started at 8:31 PM, Main at 8:41 read "Asleep 10m", with "Woke up" over the history icon and 10m. It then read "Asleep 11m" with 11m on the button once the minute turned, and now reads "Asleep 12m" with 12m at 8:43. The title is spoken "Asleep, 12 minutes, since 8:31 PM" ("10 minutes" at 8:41). The edge button is spoken "Woke up, end sleep" in the state "Asleep since 8:31 PM". When 11m first showed, the system time text at the top still said 8:41 for a moment; it has since caught up, and the scenario says nothing about it.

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

- a sleep started on the watch at 8:41 PM, with its start set back 10 minutes to 8:31 PM on the time screen, still running
- no feeds and no diapers logged

**Steps** (47)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: click at 227,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,382">

4. after: click at 75,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 75,712">

5. after: click at 841,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 841,712">

6. after: drag from 900,712 to 560,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: drag from 900,712 to 560,712">

7. after: click at 841,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 841,712">

8. 👁 watched, 0.6 s after wait 0.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after wait 0.5 s">

9. 👁 watched, 1.1 s after wait 0.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after wait 0.5 s">

10. 👁 watched, 1.6 s after wait 0.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after wait 0.5 s">

11. 👁 watched, 2.1 s after wait 0.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after wait 0.5 s">

12. 👁 watched, 2.6 s after wait 0.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.6 s after wait 0.5 s">

13. 👁 watched, click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 950,712">

14. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 950,712">

15. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 950,712">

16. 👁 watched, click at 227,382<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 227,382">

17. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 227,382">

18. 👁 watched, 1.1 s after click at 227,382<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 227,382">

19. 👁 watched, click at 155,324<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 155,324">

20. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 155,324">

21. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 155,324">

22. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after click at 155,324">

23. after: wait 0.5 s<br>
   <img src="step-23.png" width="512" alt="step 23: after: wait 0.5 s">

24. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 155,324">

25. 👁 watched, 1 s after click at 155,324<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1 s after click at 155,324">

26. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 155,324">

27. after: click at 155,324<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 155,324">

28. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 227,508">

29. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 227,508">

30. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.6 s after click at 227,508">

31. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after click at 227,508">

32. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.6 s after click at 227,508">

33. 👁 watched, click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 950,712">

34. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 950,712">

35. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 950,712">

36. 👁 watched, click at 227,250<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 227,250">

37. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 227,250">

38. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 227,250">

39. 👁 watched, click at 841,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 841,712">

40. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 841,712">

41. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.1 s after click at 841,712">

42. 👁 watched, click at 841,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 841,712">

43. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 841,712">

44. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.1 s after click at 841,712">

45. 👁 watched, wait 1 s<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, wait 1 s">

46. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 4.1 s after wait 1 s">

47. 👁 watched, 8.1 s after wait 1 s<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 8.1 s after wait 1 s">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
