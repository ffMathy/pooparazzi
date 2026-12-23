# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** With a sleep started at 9:18 PM and ended with Woke up at 9:28 PM, the second −5m tap stopped short of ten minutes, at 9:20 PM, with the heading "Woke up · −8m" and −5m disabled. This fits the limit of the first whole minute at least a minute after the start; the app shows no seconds, so the exact second could not be read. Done then brought back Logged, reading "Woke up at 9:20 PM" over "Slept 2m", which matches the clock minutes from 9:18 to 9:20.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a wake-up stays a minute after the sleep's start
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent opens Time from its Logged and taps −5m twice
Then the time stops at the first whole minute at least a minute after the start, to the second: from a start at 5:42:50, a wake-up at 5:53:05 goes back to 5:44:05, "Woke up · −9m", and −5m can't be tapped any more
And Done shows Logged "Woke up at" that time over how long the baby slept in clock minutes ("Slept 2m" there, "Slept 1m" when the seconds allow)
```

**Test data**

- a sleep started on the watch at 9:26 PM, its start moved with Time to 9:16 PM and then to 9:18 PM, so that it began 10 minutes before the wake-up
- a wake-up logged with Woke up at 9:28 PM, moved back with Time to 9:20 PM

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 695,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 695,712">

3. after: click at 695,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 695,712">

4. after: click at 825,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 825,712">

5. after: click at 825,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 825,712">

6. after: click at 825,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 825,712">

7. after: click at 227,382<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,382">

8. after: click at 825,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 825,712">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 155,324">

11. after: click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,508">

12. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 695,712">

13. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 695,712">

14. 👁 watched, 3.1 s after click at 695,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 695,712">

15. 👁 watched, 4.1 s after click at 695,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 695,712">

16. 👁 watched, 5.1 s after click at 695,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 5.1 s after click at 695,712">

17. 👁 watched, click at 695,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 695,712">

18. after: click at 695,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 695,712">

19. after: click at 695,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 695,712">

20. after: click at 227,191<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,191">

21. after: click at 825,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 825,712">

22. after: click at 825,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 825,712">

23. after: click at 227,508<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,508">

24. after: click at 227,494<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,494">

25. after: click at 825,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 825,712">

26. after: click at 825,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 825,712">

27. after: click at 240,360<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 240,360">

28. after: click at 825,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 825,712">

29. after: click at 155,324<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 155,324">

30. after: click at 155,324<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 155,324">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
