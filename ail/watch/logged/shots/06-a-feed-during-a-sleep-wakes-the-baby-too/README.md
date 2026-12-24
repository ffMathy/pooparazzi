# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** With a sleep running since 12:04 AM (Main read Asleep 5m at 12:09), logging a food feed showed Logged reading "Food at 12:09 AM" over "Woke up too". After Logged closed by itself, Main's sleep edge button reads "Start sleep" with the spoken state "Awake since 12:09 AM", the feed's time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed during a sleep wakes the baby too
Given a sleep that started 5 minutes ago
When the parent logs a food feed and Logged closes
Then Logged read "Food at" the time now over "Woke up too"
And Main's sleep edge button reads "Start sleep", in the state "Awake since" the feed's time
```

**Test data**

- a sleep started at 12:09 AM on a new watch, its start moved back 5 minutes to 12:04 AM on Time
- a food feed logged on the watch at 12:09 AM during that sleep

**Steps** (49)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,382">

5. after: click at 76,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 76,712">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 952,712">

8. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 952,712">

9. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 952,712">

10. 👁 watched, click at 572,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 572,712">

11. after: click at 952,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 952,712">

12. after: click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 840,712">

13. after: click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,494">

14. after: click at 952,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 952,712">

15. after: click at 952,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 952,712">

16. after: click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 155,324">

17. after: click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,508">

18. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 950,712">

19. 👁 watched, click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 950,712">

20. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 950,712">

21. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 950,712">

22. after: click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 950,712">

23. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 950,712">

24. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 950,712">

25. after: click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 950,712">

26. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 950,712">

27. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 950,712">

28. after: click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 950,712">

29. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 950,712">

30. 👁 watched, click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 950,712">

31. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 950,712">

32. 👁 watched, click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 950,712">

33. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 950,712">

34. 👁 watched, click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 950,712">

35. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 950,712">

36. 👁 watched, click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 950,712">

37. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 950,712">

38. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 950,712">

39. after: click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 950,712">

40. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 950,712">

41. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 950,712">

42. after: click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 950,712">

43. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 950,712">

44. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 950,712">

45. after: click at 950,712<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 950,712">

46. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 950,712">

47. 👁 watched, click at 950,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 950,712">

48. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.6 s after click at 950,712">

49. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.1 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
