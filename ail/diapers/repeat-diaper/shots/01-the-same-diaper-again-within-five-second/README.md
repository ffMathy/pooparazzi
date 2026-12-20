# RepeatDiaper · the same diaper again within five seconds

✅ **Holds.** After the second pee was saved within 5 s of the first, the watched screens showed the notice "Pee" over "Already logged at 2:54 AM" (the first pee's time) where Today had been. About 2 s later (seven 0.3 s clock steps) the notice is gone. Today is back with 0 feeds, 1 pee, 0 poop, and the Pee row still reads 2:54 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same diaper again within five seconds
Given a pee saved from the Diaper sheet a moment ago
When the parent saves a pee again, within five seconds of the first
Then the notice reads "Pee" over "Already logged at" the first change's time
And two seconds later the notice is gone, and Today is back in its place, still counting 1 pee
```

**Test data**

- one pee saved from the Diaper sheet at 2:54 AM on a fresh US install (onboarding skipped), then a second pee saved straight after; the clock was stepped at 0.3 s a step

**Steps** (59)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 233,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 233,553">

3. after: click at 87,566<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 87,566">

4. after: click at 233,647<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 233,647">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 87,566<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,566">

7. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 233,647">

8. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 233,647">

9. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 233,647">

10. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 233,647">

11. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 233,647">

12. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 233,647">

13. 👁 watched, 3.6 s after click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.6 s after click at 233,647">

14. after: click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 233,647">

15. after: click at 956,527<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 956,527">

16. after: click at 363,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 363,712">

17. after: click at 787,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 787,712">

18. after: click at 918,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 918,712">

19. after: click at 288,23<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 288,23">

20. after: click at 233,553<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 233,553">

21. after: click at 175,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 175,712">

22. after: click at 918,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 918,712">

23. after: click at 87,566<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 87,566">

24. after: click at 918,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 918,712">

25. after: click at 918,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 918,712">

26. after: click at 918,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 918,712">

27. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 233,647">

28. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 233,647">

29. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 233,647">

30. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 233,647">

31. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.6 s after click at 233,647">

32. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.1 s after click at 233,647">

33. 👁 watched, 3.6 s after click at 233,647<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.6 s after click at 233,647">

34. 👁 watched, 4.1 s after click at 233,647<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 4.1 s after click at 233,647">

35. 👁 watched, 4.6 s after click at 233,647<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 4.6 s after click at 233,647">

36. 👁 watched, 5.1 s after click at 233,647<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 5.1 s after click at 233,647">

37. 👁 watched, 5.6 s after click at 233,647<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 5.6 s after click at 233,647">

38. 👁 watched, click at 363,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 363,712">

39. after: click at 233,647<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 233,647">

40. after: click at 787,712<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 787,712">

41. after: click at 787,712<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 787,712">

42. after: click at 918,712<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 918,712">

43. after: click at 288,23<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 288,23">

44. after: click at 918,712<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 918,712">

45. after: click at 918,712<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 918,712">

46. after: click at 87,566<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 87,566">

47. after: click at 233,647<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 233,647">

48. after: click at 918,712<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 918,712">

49. after: click at 918,712<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 918,712">

50. 👁 watched, 0.5 s after click at 233,647<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.5 s after click at 233,647">

51. 👁 watched, 0.9 s after click at 233,647<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.9 s after click at 233,647">

52. 👁 watched, 1.3 s after click at 233,647<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.3 s after click at 233,647">

53. 👁 watched, 1.7 s after click at 233,647<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.7 s after click at 233,647">

54. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 2.1 s after click at 233,647">

55. 👁 watched, 2.5 s after click at 233,647<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 2.5 s after click at 233,647">

56. 👁 watched, 2.9 s after click at 233,647<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 2.9 s after click at 233,647">

57. 👁 watched, 3.3 s after click at 233,647<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 3.3 s after click at 233,647">

58. 👁 watched, 3.7 s after click at 233,647<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 3.7 s after click at 233,647">

59. 👁 watched, click at 918,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, click at 918,712">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
