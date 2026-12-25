# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** For a sleep started at 3:43 PM and ended with Woke up at 3:54 PM, tapping −5m twice stopped Time at "Woke up · −9m" over 3:45 PM, with "5 minutes earlier" listed as disabled. After Done, Logged reads "Woke up at 3:45 PM" over "Slept 2m". This matches the spec's example (−9m, Slept 2m); the app shows no seconds, so the stop was checked to the minute.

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
- a running sleep started about 10 minutes earlier, at 3:43 PM, made with the Logs box entry 'sleep 10m to now' and New: US
- a wake-up logged on the watch at 3:54 PM with Woke up, then moved to 3:45 PM
- the clock set to '0.85 s a step' so Logged stayed open

**Steps** (52)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 841,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 841,712">

3. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,494">

4. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,494">

5. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,494">

6. 👁 watched, click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 950,712">

7. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 950,712">

8. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 950,712">

9. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 950,712">

10. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 950,712">

11. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 950,712">

12. 👁 watched, drag from 940,712 to 500,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, drag from 940,712 to 500,712">

13. after: click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,494">

14. after: type “sleep 10m to now” at 630,496<br>
   <img src="step-14.png" width="512" alt="step 14: after: type “sleep 10m to now” at 630,496">

15. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 359,712">

16. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 6.1 s after click at 359,712">

17. 👁 watched, click at 912,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 912,712">

18. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 912,712">

19. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 912,712">

20. 👁 watched, click at 227,494<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 227,494">

21. 👁 watched, 0.7 s after click at 227,494<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.7 s after click at 227,494">

22. 👁 watched, 1.3 s after click at 227,494<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.3 s after click at 227,494">

23. after: click at 359,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 359,712">

24. after: click at 841,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 841,712">

25. after: click at 494,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 494,712">

26. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.6 s after click at 359,712">

27. 👁 watched, 7.1 s after click at 359,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 7.1 s after click at 359,712">

28. after: click at 359,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 359,712">

29. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 912,712">

30. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 912,712">

31. 👁 watched, click at 841,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 841,712">

32. after: click at 912,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 912,712">

33. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 227,494">

34. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,494">

35. 👁 watched, click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 950,712">

36. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 950,712">

37. 👁 watched, click at 250,360<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 250,360">

38. 👁 watched, 0.6 s after click at 250,360<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 250,360">

39. 👁 watched, 1.1 s after click at 250,360<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 250,360">

40. 👁 watched, click at 950,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 950,712">

41. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 950,712">

42. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 950,712">

43. after: click at 227,494<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 227,494">

44. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 155,324">

45. 👁 watched, click at 155,324<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 155,324">

46. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 155,324">

47. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 155,324">

48. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.6 s after click at 155,324">

49. after: click at 155,324<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 155,324">

50. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 227,508">

51. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 227,508">

52. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.6 s after click at 227,508">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
