# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** With a sleep running since 3:30 AM (Main read "Asleep 5m"), logging a food feed showed Logged reading "Food at 3:35 AM" over "Woke up too". The Feed screen was opened at 3:35 and the clock turned to 3:36 around the tap on Food, so 3:35 is taken as the time now. After Logged was closed by tapping its background, Main's sleep edge button reads "Start sleep" and is spoken "Awake since 3:35 AM", the same time as the feed ("Last feed, food, 1 minute ago, at 3:35 AM").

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

- a sleep started on the watch at 3:35 AM, its start moved back 5 minutes to 3:30 AM on Time
- a food feed logged on the watch at 3:35 AM during that sleep

**Steps** (45)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: scroll down at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: scroll down at 840,712">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: drag from 900,712 to 560,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: drag from 900,712 to 560,712">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,494">

10. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,494">

11. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,494">

12. 👁 watched, click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 950,712">

13. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 950,712">

14. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 950,712">

15. 👁 watched, click at 240,382<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 240,382">

16. 👁 watched, 0.6 s after click at 240,382<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 240,382">

17. 👁 watched, 1.1 s after click at 240,382<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 240,382">

18. 👁 watched, click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 155,324">

19. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 155,324">

20. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 155,324">

21. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 155,324">

22. after: click at 227,494<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,494">

23. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 227,508">

24. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 227,508">

25. 👁 watched, click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 950,712">

26. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 950,712">

27. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 950,712">

28. 👁 watched, click at 227,250<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 227,250">

29. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 227,250">

30. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 227,250">

31. 👁 watched, click at 227,271<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 227,271">

32. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 227,271">

33. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 227,271">

34. 👁 watched, click at 227,484<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 227,484">

35. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 227,484">

36. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 227,484">

37. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after click at 227,484">

38. 👁 watched, click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 950,712">

39. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 950,712">

40. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 950,712">

41. 👁 watched, click at 227,250<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 227,250">

42. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 227,250">

43. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 227,250">

44. 👁 watched, 1.6 s after click at 227,250<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 227,250">

45. 👁 watched, 2.1 s after click at 227,250<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 2.1 s after click at 227,250">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
