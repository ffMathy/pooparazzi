# Watch · main after waking up

✅ **Holds.** Back on Main after Woke up at 3:32 AM, the sleep edge button reads "Start sleep" over the history icon and "just now" (the clock still shows 3:32), and the screen reader gives its state as "Awake since 3:32 AM". The title line is empty: only the system time 3:32 is above the Feed row, and the screen reader reads no title.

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

- a fresh phone and watch with no feeds or diapers logged (phone's New: US)
- a sleep started on the watch, its start set 10 minutes back to 3:21 AM, ended with Woke up at 3:32 AM (Slept 11m)

**Steps** (43)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 359,712">

5. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 4.1 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 8.1 s after click at 359,712">

8. 👁 watched, click at 912,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 912,712">

9. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 912,712">

10. 👁 watched, 4.1 s after click at 912,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.1 s after click at 912,712">

11. 👁 watched, click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 227,494">

12. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,494">

13. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 227,494">

14. after: click at 359,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 359,712">

15. after: click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 840,712">

16. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 952,712">

17. 👁 watched, click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 840,712">

18. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 840,712">

19. 👁 watched, click at 227,191<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 227,191">

20. 👁 watched, 1.1 s after click at 227,191<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 227,191">

21. 👁 watched, click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 840,712">

22. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 840,712">

23. 👁 watched, click at 155,324<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 155,324">

24. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 155,324">

25. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 155,324">

26. 👁 watched, click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 155,324">

27. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 155,324">

28. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 155,324">

29. after: click at 952,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 952,712">

30. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 227,508">

31. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 227,508">

32. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.6 s after click at 227,508">

33. 👁 watched, click at 227,490<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 227,490">

34. 👁 watched, 0.6 s after click at 227,490<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 227,490">

35. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 227,490">

36. 👁 watched, 1.6 s after click at 227,490<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.6 s after click at 227,490">

37. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 227,490">

38. 👁 watched, 2.6 s after click at 227,490<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.6 s after click at 227,490">

39. 👁 watched, 3.1 s after click at 227,490<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.1 s after click at 227,490">

40. 👁 watched, 3.6 s after click at 227,490<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 3.6 s after click at 227,490">

41. 👁 watched, 4.1 s after click at 227,490<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 4.1 s after click at 227,490">

42. 👁 watched, 4.6 s after click at 227,490<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 4.6 s after click at 227,490">

43. 👁 watched, 5.1 s after click at 227,490<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 5.1 s after click at 227,490">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="main after waking up: the final screen">
