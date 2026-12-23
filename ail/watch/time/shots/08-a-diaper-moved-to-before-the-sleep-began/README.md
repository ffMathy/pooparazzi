# WatchTime · a diaper moved to before the sleep began leaves it running

✅ **Holds.** With a sleep running since 3:22 PM and Logged reading "Diaper at 3:27 PM" over "Woke up too", tapping its time, −5m twice and Done brought Logged back reading "Diaper at 3:17 PM" with "Woke up too" gone. Once Logged closed, Main showed the sleep still running: the title read "Asleep 6m" and now "Asleep 8m", since 3:22 PM, and the sleep edge button reads "Woke up". The title is past 5m because the clock was stepped and time passed; it agrees with the Diaper row's 13m since 3:17 PM. The clock at the top still reads 3:29, a minute behind both, which the scenario does not cover.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper moved to before the sleep began leaves it running
Given a sleep that started 5 minutes ago, and Logged for a plain diaper change logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done
Then Logged reads "Diaper at" the time 10 minutes ago, and "Woke up too" is gone
And once Logged has closed, Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), and the sleep edge button "Woke up"
```

**Test data**

- typed “sleep 5m to now”
- a running sleep started 5 minutes earlier, at 3:22 PM, made with the phone's Logs box ("sleep 5m to now") and New: US
- a plain diaper change logged on the watch at 3:27 PM with neither Pee nor Poop ticked, then moved to 3:17 PM
- the watch's clock set to stepped while logging and moving the diaper, then back to real time

**Steps** (61)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 228,191">

3. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 228,191">

4. after: click at 228,191<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 228,191">

5. after: click at 299,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 299,324">

6. 👁 watched, 1.1 s after click at 228,508<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 228,508">

7. 👁 watched, wait 10 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 10 s">

8. after: click at 228,508<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 228,508">

9. after: click at 228,376<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 228,376">

10. 👁 watched, 0.7 s after click at 228,497<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.7 s after click at 228,497">

11. 👁 watched, 1.3 s after click at 228,497<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.3 s after click at 228,497">

12. after: click at 228,497<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 228,497">

13. after: click at 228,360<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 228,360">

14. after: click at 76,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 76,712">

15. after: click at 695,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 695,712">

16. after: click at 494,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 494,712">

17. after: type “sleep 5m to now” at 630,490<br>
   <img src="step-17.png" width="512" alt="step 17: after: type “sleep 5m to now” at 630,490">

18. 👁 watched, click at 912,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 912,712">

19. after: click at 359,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 359,712">

20. after: click at 695,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 695,712">

21. after: click at 825,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 825,712">

22. after: click at 825,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 825,712">

23. after: click at 228,360<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 228,360">

24. after: click at 155,324<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 155,324">

25. after: click at 155,324<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 155,324">

26. after: click at 825,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 825,712">

27. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 825,712">

28. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 825,712">

29. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 825,712">

30. 👁 watched, click at 825,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 825,712">

31. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 825,712">

32. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 825,712">

33. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 825,712">

34. 👁 watched, click at 825,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 825,712">

35. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 825,712">

36. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 825,712">

37. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after click at 825,712">

38. 👁 watched, click at 825,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 825,712">

39. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 825,712">

40. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 825,712">

41. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.6 s after click at 825,712">

42. 👁 watched, click at 825,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 825,712">

43. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 825,712">

44. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 825,712">

45. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.6 s after click at 825,712">

46. 👁 watched, click at 825,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 825,712">

47. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.6 s after click at 825,712">

48. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 825,712">

49. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.6 s after click at 825,712">

50. 👁 watched, click at 695,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 695,712">

51. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 695,712">

52. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.1 s after click at 695,712">

53. 👁 watched, click at 695,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 695,712">

54. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 695,712">

55. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 2.1 s after click at 695,712">

56. 👁 watched, 3.1 s after click at 695,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 3.1 s after click at 695,712">

57. 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

58. 👁 watched, 1.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

59. 👁 watched, 2.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 2.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

60. 👁 watched, 3.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 3.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

61. 👁 watched, 4.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 4.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="a diaper moved to before the sleep began leaves it running: the final screen">
