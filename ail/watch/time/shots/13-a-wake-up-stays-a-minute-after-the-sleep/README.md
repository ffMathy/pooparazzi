# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** With a sleep started at 1:07 AM and ended with Woke up at 1:17 AM, the first −5m gave "Woke up · −5m" over 1:12 AM. The second stopped at the limit: "Woke up · −9m" over 1:08 AM instead of −10m, with −5m read as "button, disabled" and +5m still usable. Done brought Logged back reading "Woke up at 1:08 AM" over "Slept 1m", the clock minutes from 1:07 to 1:08, which the scenario allows when the seconds allow. The app shows no seconds, so the limit was checked to the minute.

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

- typed “sleep 10m to now”
- a running sleep started 10 minutes earlier, at 1:07 AM, with no earlier sleeps (phone's Logs box "sleep 10m to now", then New: US)
- the sleep ended on the watch with Woke up at 1:17 AM, then moved back to 1:08 AM
- the watch's clock held at 0.85 s a step so Logged stayed open

**Steps** (46)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 950,712">

4. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 950,712">

5. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 950,712">

6. 👁 watched, click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 840,712">

7. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 840,712">

8. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 840,712">

9. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 840,712">

10. 👁 watched, click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 840,712">

11. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 840,712">

12. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 840,712">

13. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 840,712">

14. 👁 watched, click at 494,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 494,712">

15. after: click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 950,712">

16. after: type “sleep 10m to now” at 620,490<br>
   <img src="step-16.png" width="512" alt="step 16: after: type “sleep 10m to now” at 620,490">

17. after: click at 956,497<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 956,497">

18. after: type “sleep 10m to now” at 620,497<br>
   <img src="step-18.png" width="512" alt="step 18: after: type “sleep 10m to now” at 620,497">

19. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.6 s after click at 359,712">

20. 👁 watched, click at 912,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 912,712">

21. after: click at 359,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 359,712">

22. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 227,480">

23. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 227,480">

24. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 227,480">

25. after: click at 227,480<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,480">

26. after: click at 494,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 494,712">

27. 👁 watched, click at 912,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 912,712">

28. after: click at 359,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 359,712">

29. after: click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 840,712">

30. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 227,480">

31. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 227,480">

32. 👁 watched, click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 950,712">

33. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 950,712">

34. 👁 watched, click at 227,360<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 227,360">

35. 👁 watched, 0.6 s after click at 227,360<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 227,360">

36. 👁 watched, click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 950,712">

37. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 950,712">

38. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 950,712">

39. after: click at 227,480<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 227,480">

40. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 155,324">

41. 👁 watched, click at 155,324<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 155,324">

42. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 155,324">

43. 👁 watched, click at 227,508<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 227,508">

44. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 227,508">

45. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 227,508">

46. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.6 s after click at 227,508">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
