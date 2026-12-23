# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** With the sleep's start at 10:32 PM and the wake-up at 10:42 PM, the second −5m tap stopped Time at "Woke up · −9m" over 10:33 PM instead of going to −10m, and −5m was disabled. After Done, Logged reads "Woke up at 10:33 PM" over "Slept 1m", which matches the clock minutes from 10:32 to 10:33.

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

- a sleep started on the watch at 10:42 PM, its start moved back 10 minutes to 10:32 PM through Time
- that sleep ended with Woke up at 10:42 PM (Slept 10m), then the wake-up moved back to 10:33 PM

**Steps** (29)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 695,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 695,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 825,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 825,712">

5. after: click at 227,382<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,382">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,508">

9. after: click at 825,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 825,712">

10. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 825,712">

11. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 825,712">

12. 👁 watched, click at 825,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 825,712">

13. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 825,712">

14. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 825,712">

15. 👁 watched, click at 825,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 825,712">

16. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 825,712">

17. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 825,712">

18. 👁 watched, click at 825,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 825,712">

19. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 825,712">

20. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 825,712">

21. 👁 watched, click at 825,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 825,712">

22. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 825,712">

23. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 825,712">

24. 👁 watched, wait 0.5 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, wait 0.5 s">

25. after: click at 825,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 825,712">

26. after: click at 825,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 825,712">

27. after: click at 227,360<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 227,360">

28. after: click at 155,324<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 155,324">

29. after: click at 155,324<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 155,324">

**The screen it ended on**, after: wait 0.5 s

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
