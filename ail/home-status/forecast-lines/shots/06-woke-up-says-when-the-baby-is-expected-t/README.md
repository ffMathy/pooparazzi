# ForecastLines · Woke up says when the baby is expected to wake

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Woke up says when the baby is expected to wake
Given sleeps from 12:00 PM to 1:30 PM and from 3:00 PM to 4:30 PM two, three and four days ago
When the parent taps Start sleep, then Done
Then the sleep button's second line reads "1h 30m"
And it is spoken "wakes up in about 1 hour 30 minutes, around" the time 90 minutes from now
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (75)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: click at 66,128<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 66,128">

8. after: click at 259,171<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 259,171">

9. after: click at 247,295<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 247,295">

10. after: click at 120,281<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 120,281">

11. after: click at 278,438<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 278,438">

12. after: click at 146,225<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 146,225">

13. after: click at 159,151<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,151">

14. after: click at 159,151<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,151">

15. after: click at 250,377<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 250,377">

16. 👁 watched, 0.6 s after click at 259,330<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 259,330">

17. 👁 watched, 1.1 s after click at 259,330<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 259,330">

18. 👁 watched, 1.6 s after click at 259,330<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 259,330">

19. 👁 watched, click at 281,330<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 281,330">

20. 👁 watched, 0.6 s after click at 281,330<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 281,330">

21. 👁 watched, 1.1 s after click at 281,330<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 281,330">

22. 👁 watched, 1.6 s after click at 281,330<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after click at 281,330">

23. 👁 watched, click at 247,454<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 247,454">

24. after: click at 259,330<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 259,330">

25. after: click at 120,281<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 120,281">

26. after: click at 278,438<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 278,438">

27. after: click at 146,384<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 146,384">

28. after: click at 201,162<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 201,162">

29. after: click at 158,315<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 158,315">

30. after: click at 250,377<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 250,377">

31. after: click at 233,615<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 233,615">

32. after: click at 243,654<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 243,654">

33. after: click at 66,124<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 66,124">

34. 👁 watched, 0.6 s after click at 281,171<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 281,171">

35. 👁 watched, 1.1 s after click at 281,171<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 281,171">

36. 👁 watched, 1.6 s after click at 281,171<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.6 s after click at 281,171">

37. 👁 watched, click at 255,171<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 255,171">

38. 👁 watched, 0.6 s after click at 255,171<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 255,171">

39. 👁 watched, 1.1 s after click at 255,171<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 255,171">

40. 👁 watched, 1.6 s after click at 255,171<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.6 s after click at 255,171">

41. 👁 watched, click at 247,295<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 247,295">

42. after: click at 281,171<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 281,171">

43. after: click at 120,281<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 120,281">

44. after: click at 278,438<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 278,438">

45. after: click at 146,225<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 146,225">

46. after: click at 241,233<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 241,233">

47. after: click at 159,151<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 159,151">

48. after: click at 250,377<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 250,377">

49. 👁 watched, 0.6 s after click at 281,330<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 281,330">

50. 👁 watched, 1.1 s after click at 281,330<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 281,330">

51. 👁 watched, 1.6 s after click at 281,330<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.6 s after click at 281,330">

52. 👁 watched, click at 247,454<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 247,454">

53. after: click at 281,330<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 281,330">

54. after: click at 120,281<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 120,281">

55. after: click at 278,438<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 278,438">

56. after: click at 52,442<br>
   <img src="step-56.png" width="512" alt="step 56: after: click at 52,442">

57. after: click at 124,442<br>
   <img src="step-57.png" width="512" alt="step 57: after: click at 124,442">

58. after: click at 233,615<br>
   <img src="step-58.png" width="512" alt="step 58: after: click at 233,615">

59. after: click at 243,654<br>
   <img src="step-59.png" width="512" alt="step 59: after: click at 243,654">

60. after: click at 66,124<br>
   <img src="step-60.png" width="512" alt="step 60: after: click at 66,124">

61. 👁 watched, 0.6 s after click at 259,171<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.6 s after click at 259,171">

62. 👁 watched, 1.1 s after click at 259,171<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 1.1 s after click at 259,171">

63. 👁 watched, 1.6 s after click at 259,171<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 1.6 s after click at 259,171">

64. 👁 watched, click at 247,295<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, click at 247,295">

65. after: click at 259,171<br>
   <img src="step-65.png" width="512" alt="step 65: after: click at 259,171">

66. after: click at 159,281<br>
   <img src="step-66.png" width="512" alt="step 66: after: click at 159,281">

67. after: click at 278,438<br>
   <img src="step-67.png" width="512" alt="step 67: after: click at 278,438">

68. after: click at 146,225<br>
   <img src="step-68.png" width="512" alt="step 68: after: click at 146,225">

69. after: click at 159,151<br>
   <img src="step-69.png" width="512" alt="step 69: after: click at 159,151">

70. after: click at 159,151<br>
   <img src="step-70.png" width="512" alt="step 70: after: click at 159,151">

71. after: click at 250,377<br>
   <img src="step-71.png" width="512" alt="step 71: after: click at 250,377">

72. 👁 watched, 0.6 s after click at 281,330<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 0.6 s after click at 281,330">

73. 👁 watched, 1.1 s after click at 281,330<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 1.1 s after click at 281,330">

74. 👁 watched, 1.6 s after click at 281,330<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 1.6 s after click at 281,330">

75. 👁 watched, 2.1 s after click at 281,330<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 2.1 s after click at 281,330">

**The screen it ended on**, after: click at 281,330

<img src="final.png" width="512" alt="Woke up says when the baby is expected to wake: the final screen">
