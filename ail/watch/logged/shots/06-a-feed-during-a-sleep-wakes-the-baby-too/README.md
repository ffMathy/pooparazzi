# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** After Food was tapped during a running sleep, Logged read "Food at 3:43 AM" (the time then) over "Woke up too" and closed by itself. Main is now back, with the sleep edge button reading "Start sleep" and its state spoken as "Awake since 3:43 AM", the feed's time (drawn as "just now"). The sleep was 6 minutes old rather than exactly 5 when the feed was logged, because the real-time clock moved on during setup; this does not affect the outcome.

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

- a sleep started at 3:42 AM on the watch, its start moved back 5 minutes to 3:37 AM on Time (Main read "Asleep 6m" just before the feed)
- a food feed logged on the watch at 3:43 AM during that sleep

**Steps** (47)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after wait 1 s">

6. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after wait 1 s">

7. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after wait 1 s">

8. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 4.1 s after wait 1 s">

9. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 5.1 s after wait 1 s">

10. 👁 watched, click at 227,250<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 227,250">

11. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 227,250">

12. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,250">

13. 👁 watched, 1.6 s after click at 227,250<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 227,250">

14. 👁 watched, click at 952,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 952,712">

15. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 952,712">

16. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 952,712">

17. 👁 watched, click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 840,712">

18. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 840,712">

19. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 840,712">

20. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 840,712">

21. 👁 watched, drag from 930,712 to 560,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, drag from 930,712 to 560,712">

22. after: wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: after: wait 1 s">

23. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 227,494">

24. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 227,494">

25. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 227,494">

26. after: click at 227,494<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 227,494">

27. 👁 watched, 0.6 s after click at 227,191<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 227,191">

28. 👁 watched, 1.1 s after click at 227,191<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 227,191">

29. 👁 watched, 1.6 s after click at 227,191<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 227,191">

30. after: click at 227,191<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 227,191">

31. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 155,324">

32. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 155,324">

33. after: click at 155,324<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 155,324">

34. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 227,508">

35. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 227,508">

36. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.6 s after click at 227,508">

37. 👁 watched, click at 227,270<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 227,270">

38. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 227,270">

39. 👁 watched, click at 227,484<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 227,484">

40. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 227,484">

41. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.1 s after click at 227,484">

42. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 3.1 s after click at 227,484">

43. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 4.1 s after click at 227,484">

44. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 5.1 s after click at 227,484">

45. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 6.1 s after click at 227,484">

46. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 7.1 s after click at 227,484">

47. 👁 watched, 8.1 s after click at 227,484<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 8.1 s after click at 227,484">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
