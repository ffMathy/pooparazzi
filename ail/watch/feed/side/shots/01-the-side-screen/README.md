# WatchSide · the side screen

✅ **Holds.** After tapping Breast on Feed type (Feed tapped at 3:53 PM), Side read "Which side?" over "Breast · 3:53 PM", spoken "Breast, 3:53 PM". Left and Right are both "not checked" and Save is shown. The order line was hidden at rest, and once the list was scrolled it reads "No side" under Right, above Save.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the side screen
Given Feed type, opened just now
When the parent taps Breast
Then Side reads "Which side?" over the time of the Feed tap, spoken "Breast," and that time
And Left and Right are unticked, with Save; the order line under them reads "No side", behind Save until the list is scrolled
```

**Test data**

- a fresh watch (New watch) with no feeds logged
- Feed tapped on Main at 3:53 PM, then Breast, nothing saved

**Steps** (60)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 75,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 75,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. 👁 watched, 0.6 s after click at 227,430<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,430">

5. 👁 watched, 1.1 s after click at 227,430<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,430">

6. 👁 watched, 1.6 s after click at 227,430<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 227,430">

7. 👁 watched, 2.1 s after click at 227,430<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 227,430">

8. 👁 watched, 2.6 s after click at 227,430<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 227,430">

9. 👁 watched, click at 312,281<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 312,281">

10. 👁 watched, 0.6 s after click at 312,281<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 312,281">

11. 👁 watched, 1.1 s after click at 312,281<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 312,281">

12. 👁 watched, 1.6 s after click at 312,281<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 312,281">

13. 👁 watched, click at 364,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 364,712">

14. 👁 watched, 0.6 s after click at 364,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 364,712">

15. 👁 watched, 1.1 s after click at 364,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 364,712">

16. 👁 watched, 1.6 s after click at 364,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 364,712">

17. 👁 watched, click at 227,239<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 227,239">

18. 👁 watched, 0.6 s after click at 227,239<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 227,239">

19. 👁 watched, 1.1 s after click at 227,239<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 227,239">

20. 👁 watched, 1.6 s after click at 227,239<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 227,239">

21. 👁 watched, 2.1 s after click at 227,239<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 227,239">

22. 👁 watched, 2.6 s after click at 227,239<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.6 s after click at 227,239">

23. 👁 watched, 3.1 s after click at 227,239<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.1 s after click at 227,239">

24. 👁 watched, 3.6 s after click at 227,239<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.6 s after click at 227,239">

25. 👁 watched, 4.1 s after click at 227,239<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 4.1 s after click at 227,239">

26. after: click at 227,430<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 227,430">

27. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 227,271">

28. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 227,271">

29. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 227,271">

30. 👁 watched, 2.1 s after click at 227,271<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 227,271">

31. 👁 watched, 2.6 s after click at 227,271<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.6 s after click at 227,271">

32. 👁 watched, wait 3 s<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, wait 3 s">

33. 👁 watched, 1.1 s after wait 3 s<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after wait 3 s">

34. 👁 watched, 2.1 s after wait 3 s<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.1 s after wait 3 s">

35. 👁 watched, 3.1 s after wait 3 s<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 3.1 s after wait 3 s">

36. 👁 watched, click at 227,271<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 227,271">

37. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 227,271">

38. 👁 watched, 2.1 s after click at 227,271<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.1 s after click at 227,271">

39. 👁 watched, 3.1 s after click at 227,271<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.1 s after click at 227,271">

40. 👁 watched, 4.1 s after click at 227,271<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 4.1 s after click at 227,271">

41. 👁 watched, 5.1 s after click at 227,271<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 5.1 s after click at 227,271">

42. after: click at 227,271<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 227,271">

43. 👁 watched, 1.1 s after click at 572,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 572,712">

44. 👁 watched, 2.1 s after click at 572,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.1 s after click at 572,712">

45. 👁 watched, 3.1 s after click at 572,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 3.1 s after click at 572,712">

46. 👁 watched, 4.1 s after click at 572,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 4.1 s after click at 572,712">

47. 👁 watched, click at 227,271<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 227,271">

48. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 227,271">

49. 👁 watched, 2.1 s after click at 227,271<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 2.1 s after click at 227,271">

50. 👁 watched, 3.1 s after click at 227,271<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 3.1 s after click at 227,271">

51. 👁 watched, 4.1 s after click at 227,271<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 4.1 s after click at 227,271">

52. 👁 watched, click at 227,264<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 227,264">

53. 👁 watched, 1.1 s after click at 227,264<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 227,264">

54. 👁 watched, 2.1 s after click at 227,264<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 2.1 s after click at 227,264">

55. 👁 watched, 3.1 s after click at 227,264<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 3.1 s after click at 227,264">

56. 👁 watched, scroll down at 227,350<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, scroll down at 227,350">

57. 👁 watched, 0.6 s after scroll down at 227,350<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.6 s after scroll down at 227,350">

58. 👁 watched, 1.1 s after scroll down at 227,350<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.1 s after scroll down at 227,350">

59. 👁 watched, 1.6 s after scroll down at 227,350<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.6 s after scroll down at 227,350">

60. 👁 watched, 2.1 s after scroll down at 227,350<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.1 s after scroll down at 227,350">

**The screen it ended on**, after: click at 572,712

<img src="final.png" width="512" alt="the side screen: the final screen">
