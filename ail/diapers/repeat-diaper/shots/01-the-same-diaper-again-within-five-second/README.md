# RepeatDiaper · the same diaper again within five seconds

✅ **Holds.** After the second Pee save, within a few stepped seconds of the first, the notice read "Pee" over "Already logged at 12:35 AM", which is the first change's time. About seven 0.3 s steps later (about 2 s) it was gone. Today is back in its place, still showing 0 feeds, 1 pee, 0 poop, and the last diaper is Pee at 12:35 AM.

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

- a fresh US app (onboarding skipped) on the stepped 0.3 s clock
- a pee saved from the Diaper sheet at 12:35 AM
- a second pee saved within five seconds of it

**Steps** (60)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,22">

6. after: click at 233,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,553">

7. after: click at 87,566<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 87,566">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

9. after: click at 363,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 363,712">

10. after: click at 787,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 787,712">

11. after: click at 918,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 918,712">

12. after: click at 918,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 918,712">

13. after: click at 918,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 918,712">

14. after: click at 918,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 918,712">

15. after: click at 918,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 918,712">

16. after: click at 918,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 918,712">

17. after: click at 918,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 918,712">

18. 👁 watched, 0.5 s after click at 918,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.5 s after click at 918,712">

19. 👁 watched, 0.9 s after click at 918,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.9 s after click at 918,712">

20. 👁 watched, 1.3 s after click at 918,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.3 s after click at 918,712">

21. 👁 watched, 1.7 s after click at 918,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.7 s after click at 918,712">

22. 👁 watched, 2.1 s after click at 918,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 918,712">

23. 👁 watched, 2.5 s after click at 918,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.5 s after click at 918,712">

24. 👁 watched, 2.9 s after click at 918,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.9 s after click at 918,712">

25. 👁 watched, 3.3 s after click at 918,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.3 s after click at 918,712">

26. 👁 watched, 3.7 s after click at 918,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.7 s after click at 918,712">

27. 👁 watched, click at 363,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 363,712">

28. after: click at 918,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 918,712">

29. after: click at 787,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 787,712">

30. after: click at 787,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 787,712">

31. after: click at 160,429<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 160,429">

32. after: click at 288,22<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 288,22">

33. after: click at 918,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 918,712">

34. after: click at 918,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 918,712">

35. after: click at 918,712<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 918,712">

36. after: click at 918,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 918,712">

37. after: click at 87,566<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 87,566">

38. after: click at 233,647<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 233,647">

39. 👁 watched, 0.5 s after click at 918,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.5 s after click at 918,712">

40. 👁 watched, 0.9 s after click at 918,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.9 s after click at 918,712">

41. 👁 watched, 1.3 s after click at 918,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.3 s after click at 918,712">

42. 👁 watched, 1.7 s after click at 918,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.7 s after click at 918,712">

43. 👁 watched, 2.1 s after click at 918,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.1 s after click at 918,712">

44. 👁 watched, 2.5 s after click at 918,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.5 s after click at 918,712">

45. 👁 watched, 2.9 s after click at 918,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 2.9 s after click at 918,712">

46. 👁 watched, 3.3 s after click at 918,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 3.3 s after click at 918,712">

47. 👁 watched, 3.7 s after click at 918,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 3.7 s after click at 918,712">

48. 👁 watched, click at 918,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 918,712">

49. 👁 watched, 0.6 s after click at 918,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 918,712">

50. 👁 watched, 1.1 s after click at 918,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 918,712">

51. 👁 watched, 1.6 s after click at 918,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.6 s after click at 918,712">

52. 👁 watched, 2.1 s after click at 918,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.1 s after click at 918,712">

53. 👁 watched, 2.6 s after click at 918,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 2.6 s after click at 918,712">

54. 👁 watched, click at 918,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 918,712">

55. 👁 watched, 0.6 s after click at 918,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after click at 918,712">

56. 👁 watched, 1.1 s after click at 918,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 918,712">

57. 👁 watched, click at 918,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, click at 918,712">

58. 👁 watched, 0.6 s after click at 918,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.6 s after click at 918,712">

59. 👁 watched, 1.1 s after click at 918,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.1 s after click at 918,712">

60. 👁 watched, 1.6 s after click at 918,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 1.6 s after click at 918,712">

**The screen it ended on**, after: click at 918,712

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
