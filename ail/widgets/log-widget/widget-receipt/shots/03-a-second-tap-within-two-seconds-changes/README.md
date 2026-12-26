# WidgetReceipt · a second tap within two seconds changes nothing

✅ **Holds.** On real time, a double click on the 4x2 widget's sleep button started a sleep and tapped Woke up within two seconds. The status row read "Already asleep since 8:17 AM" and the button stayed "Woke up &lt;1m", so the sleep kept running. About two seconds later (watched screen 14, 2.9 s) the row read "Sleep started at 8:17 AM" with Undo again, and it still does now. Two things seen in earlier tries: on the 0.85 s stepped clock the notice showed but was still there after 5 steps (about 4.25 s), and an earlier real-time double click never showed the notice on the watched screens, only "Sleep started at 8:17 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing
Given a sleep just started on the widget
When the parent taps its Woke up within two seconds
Then the status row reads "Already asleep since" the sleep's start, and the sleep keeps running
And two seconds later the status row reads "Sleep started at" that time again
```

**Test data**

- a fresh US install with baby setup and the welcome tour skipped, baby awake
- an earlier sleep started at 8:17 AM on the widget and cancelled within a minute, to get back to an awake baby
- a sleep started at 8:17 AM on the 4x2 widget, still running

**Steps** (65)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 710,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 710,712">

3. after: click at 830,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 830,712">

4. after: click at 830,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 830,712">

5. after: click at 830,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 830,712">

6. after: click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 830,712">

7. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 830,712">

8. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 830,712">

9. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 830,712">

10. 👁 watched, click at 710,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 710,712">

11. 👁 watched, 0.6 s after click at 710,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 710,712">

12. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 710,712">

13. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 710,712">

14. 👁 watched, click at 710,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 710,712">

15. 👁 watched, 0.5 s after click at 710,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.5 s after click at 710,712">

16. 👁 watched, 0.9 s after click at 710,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.9 s after click at 710,712">

17. 👁 watched, 1.3 s after click at 710,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.3 s after click at 710,712">

18. 👁 watched, 1.7 s after click at 710,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.7 s after click at 710,712">

19. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 710,712">

20. 👁 watched, 2.5 s after click at 710,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.5 s after click at 710,712">

21. 👁 watched, 2.9 s after click at 710,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.9 s after click at 710,712">

22. 👁 watched, 3.3 s after click at 710,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.3 s after click at 710,712">

23. 👁 watched, 3.7 s after click at 710,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.7 s after click at 710,712">

24. 👁 watched, click at 359,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 359,712">

25. after: click at 830,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 830,712">

26. after: click at 160,429<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 160,429">

27. after: click at 288,23<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 288,23">

28. after: click at 160,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 160,712">

29. 👁 watched, 0.5 s after double-click at 252,163<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.5 s after double-click at 252,163">

30. 👁 watched, 0.9 s after double-click at 252,163<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.9 s after double-click at 252,163">

31. 👁 watched, 1.3 s after double-click at 252,163<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.3 s after double-click at 252,163">

32. 👁 watched, 1.7 s after double-click at 252,163<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.7 s after double-click at 252,163">

33. 👁 watched, 2.1 s after double-click at 252,163<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after double-click at 252,163">

34. 👁 watched, 2.5 s after double-click at 252,163<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.5 s after double-click at 252,163">

35. 👁 watched, 2.9 s after double-click at 252,163<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.9 s after double-click at 252,163">

36. 👁 watched, 3.3 s after double-click at 252,163<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.3 s after double-click at 252,163">

37. 👁 watched, 3.7 s after double-click at 252,163<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 3.7 s after double-click at 252,163">

38. 👁 watched, 4.1 s after double-click at 252,163<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 4.1 s after double-click at 252,163">

39. 👁 watched, 4.5 s after double-click at 252,163<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 4.5 s after double-click at 252,163">

40. 👁 watched, 4.9 s after double-click at 252,163<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 4.9 s after double-click at 252,163">

41. 👁 watched, 5.3 s after double-click at 252,163<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 5.3 s after double-click at 252,163">

42. 👁 watched, 5.7 s after double-click at 252,163<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 5.7 s after double-click at 252,163">

43. 👁 watched, click at 252,163<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 252,163">

44. 👁 watched, 0.6 s after click at 252,163<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 252,163">

45. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 252,163">

46. 👁 watched, 1.6 s after click at 252,163<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.6 s after click at 252,163">

47. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 2.1 s after click at 252,163">

48. 👁 watched, 2.6 s after click at 252,163<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 2.6 s after click at 252,163">

49. 👁 watched, double-click at 252,163<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, double-click at 252,163">

50. 👁 watched, 0.3 s after double-click at 252,163<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.3 s after double-click at 252,163">

51. 👁 watched, 0.5 s after double-click at 252,163<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.5 s after double-click at 252,163">

52. 👁 watched, 0.7 s after double-click at 252,163<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.7 s after double-click at 252,163">

53. 👁 watched, 0.9 s after double-click at 252,163<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.9 s after double-click at 252,163">

54. 👁 watched, 1.1 s after double-click at 252,163<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after double-click at 252,163">

55. 👁 watched, 1.3 s after double-click at 252,163<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.3 s after double-click at 252,163">

56. 👁 watched, 1.5 s after double-click at 252,163<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.5 s after double-click at 252,163">

57. 👁 watched, 1.7 s after double-click at 252,163<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.7 s after double-click at 252,163">

58. 👁 watched, 1.9 s after double-click at 252,163<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.9 s after double-click at 252,163">

59. 👁 watched, 2.1 s after double-click at 252,163<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 2.1 s after double-click at 252,163">

60. 👁 watched, 2.3 s after double-click at 252,163<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.3 s after double-click at 252,163">

61. 👁 watched, 2.5 s after double-click at 252,163<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 2.5 s after double-click at 252,163">

62. 👁 watched, 2.7 s after double-click at 252,163<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 2.7 s after double-click at 252,163">

63. 👁 watched, 2.9 s after double-click at 252,163<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 2.9 s after double-click at 252,163">

64. 👁 watched, 3.1 s after double-click at 252,163<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 3.1 s after double-click at 252,163">

65. 👁 watched, 3.3 s after double-click at 252,163<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 3.3 s after double-click at 252,163">

**The screen it ended on**, after: double-click at 252,163

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
