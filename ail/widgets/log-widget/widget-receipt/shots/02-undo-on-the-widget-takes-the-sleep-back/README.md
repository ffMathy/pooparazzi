# WidgetReceipt · Undo on the widget takes the sleep back

✅ **Holds.** In real time, after one tap on Undo the 4×2 widget's status row read "Undone" and its sleep button "Start sleep" (watched screens from 0.6 s to 2.6 s after the tap). By 3.1 s the status row was empty again, and it stayed empty with the button still reading "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Undo on the widget takes the sleep back
Given a sleep just started on the widget
When the parent taps Undo on the widget
Then the status row reads "Undone" and the sleep button "Start sleep"
And two seconds later the status row is empty again
```

**Test data**

- a fresh US app with the baby awake
- a sleep started at 6:28 AM with the 4×2 widget's Start sleep, then taken back with Undo
- an earlier sleep started at 6:26 AM on the same widget with the clock stepped, also taken back with Undo

**Steps** (73)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,429">

6. 👁 watched, click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 288,23">

7. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.2 s after click at 288,23">

8. 👁 watched, click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 160,712">

9. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 160,712">

10. 👁 watched, click at 710,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 710,712">

11. after: click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 359,712">

12. 👁 watched, 0.6 s after click at 252,163<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 252,163">

13. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 252,163">

14. 👁 watched, click at 830,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 830,712">

15. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 830,712">

16. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 830,712">

17. 👁 watched, click at 265,82<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 265,82">

18. 👁 watched, 0.6 s after click at 265,82<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 265,82">

19. 👁 watched, 1.1 s after click at 265,82<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 265,82">

20. 👁 watched, click at 830,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 830,712">

21. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 830,712">

22. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 830,712">

23. 👁 watched, click at 830,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 830,712">

24. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 830,712">

25. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 830,712">

26. 👁 watched, click at 826,330<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 826,330">

27. 👁 watched, 0.6 s after click at 826,330<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 826,330">

28. 👁 watched, 1.1 s after click at 826,330<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 826,330">

29. 👁 watched, click at 830,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 830,712">

30. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 830,712">

31. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 830,712">

32. 👁 watched, click at 830,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 830,712">

33. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 830,712">

34. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 830,712">

35. 👁 watched, click at 830,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 830,712">

36. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 830,712">

37. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 830,712">

38. 👁 watched, click at 830,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 830,712">

39. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 830,712">

40. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 830,712">

41. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.6 s after click at 830,712">

42. 👁 watched, click at 710,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 710,712">

43. 👁 watched, 0.6 s after click at 710,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 710,712">

44. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 710,712">

45. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.6 s after click at 710,712">

46. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 2.1 s after click at 710,712">

47. 👁 watched, 2.6 s after click at 710,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 2.6 s after click at 710,712">

48. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 3.1 s after click at 710,712">

49. 👁 watched, 3.6 s after click at 710,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 3.6 s after click at 710,712">

50. 👁 watched, 4.1 s after click at 710,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 4.1 s after click at 710,712">

51. 👁 watched, 4.6 s after click at 710,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 4.6 s after click at 710,712">

52. 👁 watched, click at 710,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 710,712">

53. 👁 watched, 0.6 s after click at 710,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 710,712">

54. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 710,712">

55. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.6 s after click at 710,712">

56. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 2.1 s after click at 710,712">

57. 👁 watched, 2.6 s after click at 710,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 2.6 s after click at 710,712">

58. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 3.1 s after click at 710,712">

59. 👁 watched, 3.6 s after click at 710,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 3.6 s after click at 710,712">

60. 👁 watched, 4.1 s after click at 710,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 4.1 s after click at 710,712">

61. 👁 watched, 4.6 s after click at 710,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 4.6 s after click at 710,712">

62. 👁 watched, click at 252,163<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, click at 252,163">

63. after: click at 252,163<br>
   <img src="step-63.png" width="512" alt="step 63: after: click at 252,163">

64. 👁 watched, 0.6 s after click at 265,82<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.6 s after click at 265,82">

65. 👁 watched, 1.1 s after click at 265,82<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.1 s after click at 265,82">

66. 👁 watched, 1.6 s after click at 265,82<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.6 s after click at 265,82">

67. 👁 watched, 2.1 s after click at 265,82<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 2.1 s after click at 265,82">

68. 👁 watched, 2.6 s after click at 265,82<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 2.6 s after click at 265,82">

69. 👁 watched, 3.1 s after click at 265,82<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 3.1 s after click at 265,82">

70. 👁 watched, 3.6 s after click at 265,82<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 3.6 s after click at 265,82">

71. 👁 watched, 4.1 s after click at 265,82<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 4.1 s after click at 265,82">

72. 👁 watched, 4.6 s after click at 265,82<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 4.6 s after click at 265,82">

73. 👁 watched, 5.1 s after click at 265,82<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 5.1 s after click at 265,82">

**The screen it ended on**, after: click at 265,82

<img src="final.png" width="512" alt="Undo on the widget takes the sleep back: the final screen">
