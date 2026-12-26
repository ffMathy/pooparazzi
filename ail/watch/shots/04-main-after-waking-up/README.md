# Watch · main after waking up

✅ **Holds.** After Woke up at 6:32 PM, Main shows the sleep edge button reading "Start sleep" over the history icon and "just now", with the state "Awake since 6:32 PM". The title line is empty: only the system time 6:32 is above the Feed row, and the screen reader reads no title.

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

- a fresh watch (New watch) with no feeds or diapers logged
- a sleep started at 6:31 PM, its start set back 10 minutes to 6:21 PM, ended with Woke up at 6:32 PM (just after the minute turned, so logged as 11m)
- an earlier run on a fresh watch: a sleep from 6:20 PM ended with Woke up at 6:30 PM, after which Main showed "Start sleep" over "1m" at 6:31

**Steps** (36)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,382">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 228,191<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 228,191">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

9. after: click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,508">

10. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,494">

11. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,494">

12. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 227,494">

13. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 227,494">

14. 👁 watched, 2.6 s after click at 227,494<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 227,494">

15. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 227,494">

16. 👁 watched, 3.6 s after click at 227,494<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.6 s after click at 227,494">

17. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 4.1 s after click at 227,494">

18. after: click at 227,494<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,494">

19. after: click at 572,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 572,712">

20. after: click at 227,494<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,494">

21. after: wait 2 s<br>
   <img src="step-21.png" width="512" alt="step 21: after: wait 2 s">

22. after: click at 228,191<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 228,191">

23. after: wait 1 s<br>
   <img src="step-23.png" width="512" alt="step 23: after: wait 1 s">

24. after: click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 155,324">

25. after: click at 155,324<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 155,324">

26. after: click at 227,508<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 227,508">

27. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 3.1 s after wait 1 s">

28. 👁 watched, 6.1 s after wait 1 s<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 6.1 s after wait 1 s">

29. 👁 watched, click at 227,494<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 227,494">

30. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 227,494">

31. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after click at 227,494">

32. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.1 s after click at 227,494">

33. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 4.1 s after click at 227,494">

34. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 5.1 s after click at 227,494">

35. 👁 watched, 6.1 s after click at 227,494<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 6.1 s after click at 227,494">

36. 👁 watched, 7.1 s after click at 227,494<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 7.1 s after click at 227,494">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="main after waking up: the final screen">
