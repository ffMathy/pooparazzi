# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** After Food was tapped during the running sleep, Logged read "Food at 5:37 AM" (the clock was at 5:37) over "Woke up too". When it closed by itself after about five seconds, Main's sleep edge button read "Start sleep", with the spoken state "Awake since 5:37 AM", the feed's time. The sleep was 6 minutes old at the feed in this run, as the minute turned during setup; an earlier run at exactly 5 minutes gave the same texts, with 5:35 AM.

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

- a sleep started on the watch at 5:36 AM, its start moved back 5 minutes to 5:31 AM
- a food feed logged on the watch at 5:37 AM during that sleep
- an earlier run, since reset: a sleep from 5:30 AM and a food feed at 5:35 AM

**Steps** (50)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 912,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 912,712">

5. after: click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,494">

6. after: click at 250,381<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 250,381">

7. after: click at 75,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 75,712">

8. after: click at 228,191<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 228,191">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,508">

11. after: click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,271">

12. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 227,484">

13. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,484">

14. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 227,484">

15. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 227,484">

16. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.6 s after click at 227,484">

17. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 227,484">

18. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.6 s after click at 227,484">

19. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 227,484">

20. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.6 s after click at 227,484">

21. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 5.1 s after click at 227,484">

22. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 5.6 s after click at 227,484">

23. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 6.1 s after click at 227,484">

24. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 6.6 s after click at 227,484">

25. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 7.1 s after click at 227,484">

26. 👁 watched, click at 494,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 494,712">

27. after: click at 227,484<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 227,484">

28. after: click at 359,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 359,712">

29. after: click at 912,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 912,712">

30. after: click at 227,494<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 227,494">

31. after: wait 6 s<br>
   <img src="step-31.png" width="512" alt="step 31: after: wait 6 s">

32. after: click at 228,191<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 228,191">

33. after: click at 155,324<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 155,324">

34. after: click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 227,508">

35. after: click at 227,271<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 227,271">

36. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 227,484">

37. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 227,484">

38. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.6 s after click at 227,484">

39. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after click at 227,484">

40. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.6 s after click at 227,484">

41. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 3.1 s after click at 227,484">

42. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 3.6 s after click at 227,484">

43. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 4.1 s after click at 227,484">

44. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 4.6 s after click at 227,484">

45. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 5.1 s after click at 227,484">

46. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 5.6 s after click at 227,484">

47. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 6.1 s after click at 227,484">

48. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 6.6 s after click at 227,484">

49. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 7.1 s after click at 227,484">

50. 👁 watched, 7.6 s after click at 227,484<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 7.6 s after click at 227,484">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
