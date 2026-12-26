# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** With a sleep from 1:22 AM ended at 1:32 AM, the second −5m stopped at "Woke up · −8m", 1:24 AM, instead of going on to −10m, and −5m was disabled. That is the first whole-minute step at least a minute after the start, because the wake-up's seconds fall before the start's, so 1:23 would be under a minute (the spec's −9m is for its own example times). Done brought back Logged reading "Woke up at 1:24 AM" over "Slept 2m", the clock minutes from 1:22 to 1:24.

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

- a new watch with a sleep started at 1:31 AM, its start moved back to 1:22 AM through Time
- that sleep ended with Woke up at 1:32 AM (Slept 10m), then the wake-up moved back to 1:24 AM (Slept 2m)

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after wait 1 s">

6. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after wait 1 s">

7. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after wait 1 s">

8. 👁 watched, click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 840,712">

9. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 840,712">

10. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 840,712">

11. 👁 watched, click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 840,712">

12. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 840,712">

13. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 840,712">

14. 👁 watched, click at 228,191<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 228,191">

15. after: wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 1 s">

16. after: click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 155,324">

17. after: click at 155,324<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 155,324">

18. after: click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,508">

19. after: click at 228,191<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 228,191">

20. after: scroll down at 227,400<br>
   <img src="step-20.png" width="512" alt="step 20: after: scroll down at 227,400">

21. after: click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,508">

22. after: click at 227,494<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,494">

23. after: click at 227,360<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,360">

24. after: click at 76,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 76,712">

25. after: click at 572,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 572,712">

26. after: click at 227,494<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 227,494">

27. after: wait 5 s<br>
   <img src="step-27.png" width="512" alt="step 27: after: wait 5 s">

28. after: click at 228,191<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 228,191">

29. after: click at 155,324<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 155,324">

30. after: click at 155,324<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 155,324">

31. after: click at 227,508<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 227,508">

32. after: click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 840,712">

33. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 228,191">

34. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 228,191">

35. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 228,191">

36. 👁 watched, click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 950,712">

37. after: click at 228,191<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 228,191">

38. after: click at 227,508<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 227,508">

39. after: click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 950,712">

40. after: click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 950,712">

41. after: click at 155,324<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 155,324">

42. after: click at 155,324<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 155,324">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
