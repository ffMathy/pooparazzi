# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** After tapping Food at 8:19 PM during a running sleep, Logged read "Food at 8:19 PM" over "Woke up too" (watched screens 1 to 10), then closed by itself. Main's sleep edge button now reads "Start sleep" (shown with "just now"), and its spoken state is "Awake since 8:19 PM", the feed's time. The sleep start was set 5 minutes back to 8:13 PM, but the minute turned before the feed was logged, so Main read "Asleep 6m" just before it.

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

- a sleep started on the watch at 8:18 PM, its start moved back 5 minutes to 8:13 PM
- a food feed logged on the watch at 8:19 PM during that sleep

**Steps** (39)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,494">

4. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,494">

5. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,494">

6. after: click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,494">

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. after: drag from 900,712 to 560,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: drag from 900,712 to 560,712">

9. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,494">

10. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,494">

11. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,494">

12. after: click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,494">

13. after: wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 1 s">

14. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 228,191">

15. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 228,191">

16. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 228,191">

17. after: click at 228,191<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 228,191">

18. after: click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 155,324">

19. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 227,508">

20. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 227,508">

21. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 227,508">

22. 👁 watched, click at 227,271<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 227,271">

23. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 227,271">

24. 👁 watched, click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 227,484">

25. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 227,484">

26. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 227,484">

27. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after click at 227,484">

28. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 227,484">

29. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.6 s after click at 227,484">

30. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.1 s after click at 227,484">

31. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.6 s after click at 227,484">

32. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 4.1 s after click at 227,484">

33. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 4.6 s after click at 227,484">

34. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 5.1 s after click at 227,484">

35. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 5.6 s after click at 227,484">

36. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 6.1 s after click at 227,484">

37. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 6.6 s after click at 227,484">

38. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 7.1 s after click at 227,484">

39. 👁 watched, 7.6 s after click at 227,484<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 7.6 s after click at 227,484">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
