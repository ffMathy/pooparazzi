# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** With a sleep started at 10:51 PM and ended with Woke up at 11:01 PM, the second −5m tap stopped Time at "Woke up · −8m", 10:53 PM, instead of −10m, and −5m was then disabled (screen reader: "5 minutes earlier · button, disabled"). −8m rather than the example's −9m fits the rule when the wake-up's seconds are below the start's, as 10:52 would then be under a minute after the start; the app shows no seconds, so that order is inferred. Done shows Logged "Woke up at 10:53 PM" over "Slept 2m", the clock minutes from 10:51 to 10:53.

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

- a sleep started on the watch at 10:57 PM, its start moved to 10:47 PM and then to 10:51 PM
- that sleep ended with Woke up at 11:01 PM, when Main read "Asleep 10m"
- the wake-up moved back to 10:53 PM with −5m twice and Done

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,382">

5. after: click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 155,324">

6. after: wait 0.3 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.3 s">

7. after: wait 0.3 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 0.3 s">

8. 👁 watched, 0.6 s after wait 0.3 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after wait 0.3 s">

9. 👁 watched, 1.1 s after wait 0.3 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after wait 0.3 s">

10. 👁 watched, 1.6 s after wait 0.3 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after wait 0.3 s">

11. 👁 watched, 2.1 s after wait 0.3 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after wait 0.3 s">

12. 👁 watched, 2.6 s after wait 0.3 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.6 s after wait 0.3 s">

13. 👁 watched, click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 840,712">

14. after: wait 0.3 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 0.3 s">

15. after: click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 840,712">

16. after: click at 240,191<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 240,191">

17. after: scroll down at 227,400<br>
   <img src="step-17.png" width="512" alt="step 17: after: scroll down at 227,400">

18. after: click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,508">

19. after: wait 15 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 15 s">

20. after: click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 840,712">

21. after: click at 227,494<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,494">

22. after: click at 227,382<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,382">

23. after: wait 0.3 s<br>
   <img src="step-23.png" width="512" alt="step 23: after: wait 0.3 s">

24. after: wait 0.3 s<br>
   <img src="step-24.png" width="512" alt="step 24: after: wait 0.3 s">

**The screen it ended on**, after: wait 0.3 s

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
