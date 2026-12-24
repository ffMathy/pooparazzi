# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping Woke up right after the sleep started and its Logged was closed by a background tap turned the edge button to "Already" over "asleep", spoken "Already asleep", while the title stayed "Asleep &lt;1m". After about two seconds of the app's stepped clock the button reads "Woke up" again, and the sleep is still running: "Asleep &lt;1m", "Asleep since 12:00 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing on the watch
Given a sleep started a second ago, its Logged closed with a tap on the background
When the parent taps Woke up
Then the sleep edge button reads "Already" over "asleep", spoken "Already asleep", and the sleep keeps running
And two seconds later it reads "Woke up" again
```

**Test data**

- a sleep started on the watch at 12:00 PM, its "Asleep at" Logged closed with a tap on the background
- the simulator's clock set to 0.3 s a step, so the second tap fell within two seconds of the start
- earlier sleeps ended as "Sleep cancelled" to get back to awake

**Steps** (54)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 60,400<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 60,400">

5. after: click at 60,400<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 60,400">

6. after: click at 25,300<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 25,300">

7. 👁 watched, 0.5 s after click at 227,480<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.5 s after click at 227,480">

8. 👁 watched, 0.9 s after click at 227,480<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.9 s after click at 227,480">

9. 👁 watched, 1.3 s after click at 227,480<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.3 s after click at 227,480">

10. 👁 watched, 1.7 s after click at 227,480<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.7 s after click at 227,480">

11. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 227,480">

12. 👁 watched, 2.5 s after click at 227,480<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.5 s after click at 227,480">

13. 👁 watched, 2.9 s after click at 227,480<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.9 s after click at 227,480">

14. 👁 watched, 3.3 s after click at 227,480<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.3 s after click at 227,480">

15. 👁 watched, 3.7 s after click at 227,480<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.7 s after click at 227,480">

16. 👁 watched, click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 840,712">

17. after: click at 227,480<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,480">

18. after: click at 25,300<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 25,300">

19. after: click at 25,300<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 25,300">

20. after: click at 25,300<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 25,300">

21. after: click at 25,300<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 25,300">

22. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 227,480">

23. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 227,480">

24. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 227,480">

25. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 227,480">

26. 👁 watched, 2.6 s after click at 227,480<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.6 s after click at 227,480">

27. 👁 watched, 3.1 s after click at 227,480<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 3.1 s after click at 227,480">

28. 👁 watched, 3.6 s after click at 227,480<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 3.6 s after click at 227,480">

29. 👁 watched, 4.1 s after click at 227,480<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 4.1 s after click at 227,480">

30. 👁 watched, 4.6 s after click at 227,480<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 4.6 s after click at 227,480">

31. 👁 watched, wait 1 s<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, wait 1 s">

32. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after wait 1 s">

33. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after wait 1 s">

34. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after wait 1 s">

35. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after wait 1 s">

36. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.6 s after wait 1 s">

37. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 3.1 s after wait 1 s">

38. 👁 watched, 3.6 s after wait 1 s<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.6 s after wait 1 s">

39. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 4.1 s after wait 1 s">

40. 👁 watched, 4.6 s after wait 1 s<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 4.6 s after wait 1 s">

41. 👁 watched, click at 25,300<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 25,300">

42. 👁 watched, 0.6 s after click at 25,300<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 25,300">

43. 👁 watched, 1.1 s after click at 25,300<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 25,300">

44. 👁 watched, 1.6 s after click at 25,300<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 25,300">

45. 👁 watched, click at 25,300<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 25,300">

46. 👁 watched, 0.6 s after click at 25,300<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 25,300">

47. 👁 watched, 1.1 s after click at 25,300<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 25,300">

48. 👁 watched, click at 25,300<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 25,300">

49. 👁 watched, 0.6 s after click at 25,300<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 25,300">

50. 👁 watched, click at 25,300<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 25,300">

51. 👁 watched, 0.6 s after click at 25,300<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.6 s after click at 25,300">

52. 👁 watched, click at 25,300<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 25,300">

53. 👁 watched, 0.6 s after click at 25,300<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 25,300">

54. 👁 watched, 1.1 s after click at 25,300<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 25,300">

**The screen it ended on**, after: click at 227,480

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
