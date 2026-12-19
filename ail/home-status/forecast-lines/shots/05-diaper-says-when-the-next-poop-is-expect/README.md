# ForecastLines · Diaper says when the next poop is expected

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Diaper says when the next poop is expected
Given poop diapers at 9:00 AM and 9:00 PM on each of the last four days, and a poop diaper logged now
Then Diaper's second line reads "12h 00m"
And it is spoken "next poop in about 12 hours, around" the time 12 hours from now
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (68)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,27">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: click at 253,124<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 253,124">

8. after: click at 231,362<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 231,362">

9. 👁 watched, 0.6 s after click at 259,171<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 259,171">

10. 👁 watched, 1.1 s after click at 259,171<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 259,171">

11. 👁 watched, 1.6 s after click at 259,171<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 259,171">

12. 👁 watched, click at 146,224<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 146,224">

13. 👁 watched, 0.6 s after click at 146,224<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 146,224">

14. 👁 watched, 1.1 s after click at 146,224<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 146,224">

15. 👁 watched, click at 77,233<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 77,233">

16. after: click at 259,171<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 259,171">

17. after: click at 159,151<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 159,151">

18. after: click at 250,376<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 250,376">

19. after: scroll down at 159,480<br>
   <img src="step-19.png" width="512" alt="step 19: after: scroll down at 159,480">

20. after: click at 244,558<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 244,558">

21. after: click at 233,614<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 233,614">

22. after: click at 36,78<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 36,78">

23. after: click at 243,654<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 243,654">

24. after: click at 253,124<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 253,124">

25. after: click at 231,362<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 231,362">

26. after: click at 146,224<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 146,224">

27. after: click at 77,233<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 77,233">

28. after: click at 159,151<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 159,151">

29. after: click at 252,49<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 252,49">

30. after: click at 250,376<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 250,376">

31. after: click at 233,614<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 233,614">

32. after: click at 243,654<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 243,654">

33. 👁 watched, 0.6 s after click at 249,255<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 249,255">

34. 👁 watched, 1.1 s after click at 249,255<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 249,255">

35. 👁 watched, click at 247,376<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 247,376">

36. after: click at 249,255<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 249,255">

37. after: click at 198,281<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 198,281">

38. after: click at 278,438<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 278,438">

39. after: click at 253,124<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 253,124">

40. after: click at 231,362<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 231,362">

41. after: click at 146,224<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 146,224">

42. after: click at 77,233<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 77,233">

43. after: click at 159,151<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 159,151">

44. after: click at 252,49<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 252,49">

45. after: click at 250,376<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 250,376">

46. after: click at 233,614<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 233,614">

47. after: click at 36,78<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 36,78">

48. after: click at 243,654<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 243,654">

49. after: click at 253,125<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 253,125">

50. after: click at 231,362<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 231,362">

51. after: click at 146,224<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 146,224">

52. after: click at 77,233<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 77,233">

53. after: click at 159,151<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 159,151">

54. after: click at 250,376<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 250,376">

55. after: click at 233,614<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 233,614">

56. after: click at 243,654<br>
   <img src="step-56.png" width="512" alt="step 56: after: click at 243,654">

57. 👁 watched, 0.6 s after click at 244,251<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.6 s after click at 244,251">

58. 👁 watched, 1.1 s after click at 244,251<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.1 s after click at 244,251">

59. 👁 watched, 1.6 s after click at 244,251<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.6 s after click at 244,251">

60. 👁 watched, click at 249,255<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 249,255">

61. 👁 watched, 0.6 s after click at 249,255<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.6 s after click at 249,255">

62. 👁 watched, 1.1 s after click at 249,255<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 1.1 s after click at 249,255">

63. 👁 watched, click at 247,376<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, click at 247,376">

64. after: click at 244,251<br>
   <img src="step-64.png" width="512" alt="step 64: after: click at 244,251">

65. after: click at 159,281<br>
   <img src="step-65.png" width="512" alt="step 65: after: click at 159,281">

66. after: click at 278,438<br>
   <img src="step-66.png" width="512" alt="step 66: after: click at 278,438">

67. after: click at 253,124<br>
   <img src="step-67.png" width="512" alt="step 67: after: click at 253,124">

68. after: click at 231,362<br>
   <img src="step-68.png" width="512" alt="step 68: after: click at 231,362">

**The screen it ended on**, after: click at 146,224

<img src="final.png" width="512" alt="Diaper says when the next poop is expected: the final screen">
