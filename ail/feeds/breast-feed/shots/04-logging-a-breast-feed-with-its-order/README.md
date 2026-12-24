# BreastFeed · logging a breast feed with its order

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with its order
Given a new install with no feeds, and the Breast step of a sheet nudged back 20 minutes, with Left and then Right ticked
When the parent taps Log feed
Then the sheet closes and no receipt follows
And the Lamp reads "Last fed" 20 minutes ago, with the feed's time and "Left → Right"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (69)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 52,372<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,372">

7. after: click at 203,372<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 203,372">

8. after: click at 159,431<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,431">

9. after: click at 87,566<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 87,566">

10. after: click at 231,566<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 231,566">

11. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 233,647">

12. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 233,647">

13. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 233,647">

14. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 233,647">

15. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.6 s after click at 233,647">

16. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 233,647">

17. 👁 watched, 3.6 s after click at 233,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.6 s after click at 233,647">

18. 👁 watched, 4.1 s after click at 233,647<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.1 s after click at 233,647">

19. 👁 watched, 4.6 s after click at 233,647<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.6 s after click at 233,647">

20. 👁 watched, click at 710,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 710,712">

21. after: click at 233,647<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 233,647">

22. after: click at 359,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 359,712">

23. after: click at 710,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 710,712">

24. after: click at 830,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 830,712">

25. after: click at 830,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 830,712">

26. after: click at 830,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 830,712">

27. after: click at 830,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 830,712">

28. after: click at 830,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 830,712">

29. after: click at 830,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 830,712">

30. after: click at 830,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 830,712">

31. after: click at 830,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 830,712">

32. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 233,647">

33. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 233,647">

34. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 233,647">

35. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after click at 233,647">

36. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.6 s after click at 233,647">

37. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 3.1 s after click at 233,647">

38. 👁 watched, 3.6 s after click at 233,647<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.6 s after click at 233,647">

39. 👁 watched, 4.1 s after click at 233,647<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 4.1 s after click at 233,647">

40. 👁 watched, 4.6 s after click at 233,647<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 4.6 s after click at 233,647">

41. 👁 watched, click at 359,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 359,712">

42. after: click at 233,647<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 233,647">

43. after: click at 710,712<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 710,712">

44. after: click at 830,712<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 830,712">

45. after: click at 830,712<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 830,712">

46. after: click at 830,712<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 830,712">

47. after: click at 830,712<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 830,712">

48. after: click at 830,712<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 830,712">

49. after: click at 830,712<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 830,712">

50. after: click at 830,712<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 830,712">

51. after: click at 830,712<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 830,712">

52. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.6 s after click at 233,647">

53. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 233,647">

54. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.6 s after click at 233,647">

55. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 2.1 s after click at 233,647">

56. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 2.6 s after click at 233,647">

57. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 3.1 s after click at 233,647">

58. 👁 watched, 3.6 s after click at 233,647<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 3.6 s after click at 233,647">

59. 👁 watched, 4.1 s after click at 233,647<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 4.1 s after click at 233,647">

60. 👁 watched, 4.6 s after click at 233,647<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 4.6 s after click at 233,647">

61. 👁 watched, click at 359,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, click at 359,712">

62. after: click at 233,647<br>
   <img src="step-62.png" width="512" alt="step 62: after: click at 233,647">

63. after: click at 160,429<br>
   <img src="step-63.png" width="512" alt="step 63: after: click at 160,429">

64. after: click at 288,23<br>
   <img src="step-64.png" width="512" alt="step 64: after: click at 288,23">

65. 👁 watched, 0.6 s after click at 85,553<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.6 s after click at 85,553">

66. 👁 watched, click at 710,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, click at 710,712">

67. after: click at 85,553<br>
   <img src="step-67.png" width="512" alt="step 67: after: click at 85,553">

68. after: click at 830,712<br>
   <img src="step-68.png" width="512" alt="step 68: after: click at 830,712">

69. after: click at 830,712<br>
   <img src="step-69.png" width="512" alt="step 69: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="logging a breast feed with its order: the final screen">
