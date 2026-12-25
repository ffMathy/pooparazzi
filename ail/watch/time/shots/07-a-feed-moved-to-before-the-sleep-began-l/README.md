# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** After -5m twice and Done, Logged read "Food at 4:12 AM" (10 minutes before 4:22) and "Woke up too" was gone. Once Logged closed, Main's title reads "Asleep 7m" at 4:24, which is the time since the sleep's start at 4:17 (it would be 5m at 4:22; the clock moved on while Logged was open), and the sleep edge button reads "Woke up". The sleep was left running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed moved to before the sleep began leaves it running
Given a sleep that started 5 minutes ago, and Logged for a food feed logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done
Then Logged reads "Food at" the time 10 minutes ago, and "Woke up too" is gone
And once Logged has closed, Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), and the sleep edge button "Woke up"
```

**Test data**

- a new watch with a sleep started at 4:22 AM, its start moved back to 4:17 AM (5 minutes before the feed)
- a food feed logged at 4:22 AM during that sleep, with Logged reading "Woke up too", then moved to 4:12 AM

**Steps** (61)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,480">

3. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,480">

4. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 227,480">

5. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 227,480">

6. after: click at 227,480<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,480">

7. 👁 watched, 0.6 s after click at 245,191<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 245,191">

8. 👁 watched, 1.1 s after click at 245,191<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 245,191">

9. 👁 watched, 1.6 s after click at 245,191<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 245,191">

10. after: click at 245,191<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 245,191">

11. after: click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 155,324">

12. after: scroll down at 227,400<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll down at 227,400">

13. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 227,508">

14. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 227,508">

15. 👁 watched, click at 227,271<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 227,271">

16. after: click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,508">

17. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.5 s after click at 227,484">

18. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.9 s after click at 227,484">

19. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.3 s after click at 227,484">

20. after: click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,484">

21. after: click at 245,360<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 245,360">

22. after: click at 75,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 75,712">

23. after: click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 840,712">

24. after: wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: after: wait 1 s">

25. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 952,712">

26. 👁 watched, click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 950,712">

27. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 950,712">

28. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 950,712">

29. 👁 watched, click at 572,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 572,712">

30. after: click at 952,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 952,712">

31. 👁 watched, 3.6 s after click at 227,490<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.6 s after click at 227,490">

32. 👁 watched, click at 245,191<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 245,191">

33. after: click at 227,490<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 227,490">

34. after: click at 155,324<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 155,324">

35. after: click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 227,508">

36. after: click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 840,712">

37. after: click at 227,271<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 227,271">

38. after: click at 227,484<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 227,484">

39. after: click at 950,712<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 950,712">

40. after: wait 0.5 s<br>
   <img src="step-40.png" width="512" alt="step 40: after: wait 0.5 s">

41. after: click at 950,712<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 950,712">

42. after: click at 155,324<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 155,324">

43. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 227,508">

44. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 227,508">

45. 👁 watched, click at 840,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 840,712">

46. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after click at 840,712">

47. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 2.1 s after click at 840,712">

48. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 3.1 s after click at 840,712">

49. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 4.1 s after click at 840,712">

50. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 5.1 s after click at 840,712">

51. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 6.1 s after click at 840,712">

52. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 7.1 s after click at 840,712">

53. 👁 watched, click at 840,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 840,712">

54. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 840,712">

55. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 2.1 s after click at 840,712">

56. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 3.1 s after click at 840,712">

57. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 4.1 s after click at 840,712">

58. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 5.1 s after click at 840,712">

59. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 6.1 s after click at 840,712">

60. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 7.1 s after click at 840,712">

61. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
