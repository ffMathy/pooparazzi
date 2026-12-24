# Watch · main while the baby sleeps

✅ **Holds.** With a sleep started at 4:42 PM, Main at 4:52 read "Asleep 10m" on the title and "Woke up" over the history icon and 10m. Now at 4:53 the title reads "Asleep 11m", spoken "Asleep, 11 minutes, since 4:42 PM", and the sleep edge button reads "Woke up" over the history icon and "11m", spoken "Woke up, end sleep" in the state "Asleep since 4:42 PM".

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

- a sleep started on the watch at 4:49 PM, its start moved to 4:42 PM on the start-time screen, so it was 10 minutes old at 4:52 PM
- an earlier sleep started at 4:47 PM and ended after 1 minute, which the app cancelled

**Steps** (51)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: click at 227,381<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,381">

4. after: click at 76,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 76,712">

5. after: click at 841,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 841,712">

6. after: click at 841,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 841,712">

7. after: click at 227,480<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,480">

8. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 950,712">

9. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 950,712">

10. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 950,712">

11. 👁 watched, click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 227,494">

12. after: click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 950,712">

13. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 950,712">

14. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 950,712">

15. 👁 watched, click at 841,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 841,712">

16. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 841,712">

17. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 841,712">

18. 👁 watched, click at 227,494<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 227,494">

19. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 227,494">

20. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 227,494">

21. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.1 s after click at 227,494">

22. after: click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 950,712">

23. after: click at 494,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 494,712">

24. 👁 watched, 1.2 s after wait 2 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.2 s after wait 2 s">

25. 👁 watched, 2.2 s after wait 2 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.2 s after wait 2 s">

26. 👁 watched, click at 912,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 912,712">

27. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 912,712">

28. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 912,712">

29. 👁 watched, click at 228,191<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 228,191">

30. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 228,191">

31. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 228,191">

32. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.6 s after click at 228,191">

33. 👁 watched, 2.1 s after click at 228,191<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 228,191">

34. after: wait 2 s<br>
   <img src="step-34.png" width="512" alt="step 34: after: wait 2 s">

35. after: click at 155,324<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 155,324">

36. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 227,508">

37. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 227,508">

38. 👁 watched, click at 228,191<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 228,191">

39. after: click at 227,508<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 227,508">

40. after: scroll up at 227,250<br>
   <img src="step-40.png" width="512" alt="step 40: after: scroll up at 227,250">

41. after: scroll up at 227,250<br>
   <img src="step-41.png" width="512" alt="step 41: after: scroll up at 227,250">

42. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 227,508">

43. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.1 s after click at 227,508">

44. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 3.1 s after click at 227,508">

45. after: click at 227,508<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 227,508">

46. 👁 watched, 3.1 s after wait 15 s<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 3.1 s after wait 15 s">

47. 👁 watched, 6.1 s after wait 15 s<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 6.1 s after wait 15 s">

48. 👁 watched, wait 15 s<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, wait 15 s">

49. 👁 watched, 3.1 s after wait 15 s<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 3.1 s after wait 15 s">

50. 👁 watched, 6.1 s after wait 15 s<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 6.1 s after wait 15 s">

51. 👁 watched, 9.1 s after wait 15 s<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 9.1 s after wait 15 s">

**The screen it ended on**, after: wait 15 s

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
