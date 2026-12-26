# AddPastEntry · every kind of past feed is listed by its kind

✅ **Holds.** History on "Yesterday · Fri 25 Dec" lists "Breast · Left" 10:00 AM, "Food" 9:00 AM and "Bottle · Milk" 8:00 AM, in that order: newest first, each with its time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: every kind of past feed is listed by its kind
Given past feeds yesterday: a Bottle of Milk at 8:00 AM, a Food at 9:00 AM and a Breast on the Left at 10:00 AM
Then yesterday lists "Breast · Left", "Food" and "Bottle · Milk", newest first, each with its time
```

**Test data**

- a new install (US) with onboarding skipped
- a past feed yesterday at 8:00 AM: Bottle, Milk
- a past feed yesterday at 9:00 AM: Food
- a past feed yesterday at 10:00 AM: Breast, Left

**Steps** (69)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 4.1 s after click at 359,712">

3. 👁 watched, click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,429">

4. 👁 watched, 1.6 s after click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 160,429">

5. 👁 watched, click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 288,23">

6. 👁 watched, 1.6 s after click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 288,23">

7. 👁 watched, click at 204,26<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 204,26">

8. 👁 watched, 1.1 s after click at 204,26<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 204,26">

9. 👁 watched, click at 243,654<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 243,654">

10. 👁 watched, 1.1 s after click at 243,654<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 243,654">

11. 👁 watched, click at 160,205<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 160,205">

12. 👁 watched, 0.8 s after click at 160,205<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.8 s after click at 160,205">

13. 👁 watched, click at 75,450<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 75,450">

14. 👁 watched, 0.8 s after click at 75,450<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.8 s after click at 75,450">

15. 👁 watched, click at 260,252<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 260,252">

16. 👁 watched, 0.8 s after click at 260,252<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.8 s after click at 260,252">

17. 👁 watched, click at 237,337<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 237,337">

18. 👁 watched, 0.8 s after click at 237,337<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.8 s after click at 237,337">

19. 👁 watched, click at 147,305<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 147,305">

20. 👁 watched, 0.8 s after click at 147,305<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.8 s after click at 147,305">

21. 👁 watched, click at 88,274<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 88,274">

22. 👁 watched, 0.8 s after click at 88,274<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.8 s after click at 88,274">

23. 👁 watched, click at 159,151<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 159,151">

24. 👁 watched, 0.8 s after click at 159,151<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.8 s after click at 159,151">

25. 👁 watched, click at 250,377<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 250,377">

26. 👁 watched, 0.8 s after click at 250,377<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.8 s after click at 250,377">

27. 👁 watched, click at 233,615<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 233,615">

28. 👁 watched, 0.8 s after click at 233,615<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.8 s after click at 233,615">

29. 👁 watched, click at 243,654<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 243,654">

30. 👁 watched, 0.8 s after click at 243,654<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.8 s after click at 243,654">

31. 👁 watched, click at 253,205<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 253,205">

32. 👁 watched, 0.8 s after click at 253,205<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.8 s after click at 253,205">

33. 👁 watched, click at 260,252<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 260,252">

34. 👁 watched, 0.8 s after click at 260,252<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.8 s after click at 260,252">

35. 👁 watched, click at 237,337<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 237,337">

36. 👁 watched, 0.8 s after click at 237,337<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.8 s after click at 237,337">

37. 👁 watched, click at 147,305<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 147,305">

38. 👁 watched, 0.8 s after click at 147,305<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.8 s after click at 147,305">

39. 👁 watched, click at 77,233<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 77,233">

40. 👁 watched, 0.8 s after click at 77,233<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.8 s after click at 77,233">

41. 👁 watched, click at 159,151<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 159,151">

42. 👁 watched, 0.8 s after click at 159,151<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.8 s after click at 159,151">

43. 👁 watched, click at 250,377<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 250,377">

44. 👁 watched, 0.8 s after click at 250,377<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.8 s after click at 250,377">

45. 👁 watched, click at 233,615<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 233,615">

46. 👁 watched, 0.8 s after click at 233,615<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.8 s after click at 233,615">

47. 👁 watched, click at 243,654<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 243,654">

48. 👁 watched, 0.8 s after click at 243,654<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.8 s after click at 243,654">

49. 👁 watched, click at 65,205<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 65,205">

50. 👁 watched, 0.8 s after click at 65,205<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.8 s after click at 65,205">

51. 👁 watched, click at 87,477<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 87,477">

52. 👁 watched, 0.8 s after click at 87,477<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.8 s after click at 87,477">

53. 👁 watched, click at 260,252<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 260,252">

54. 👁 watched, 0.8 s after click at 260,252<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.8 s after click at 260,252">

55. 👁 watched, click at 237,337<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, click at 237,337">

56. 👁 watched, 0.8 s after click at 237,337<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.8 s after click at 237,337">

57. 👁 watched, click at 147,305<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, click at 147,305">

58. 👁 watched, 0.8 s after click at 147,305<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.8 s after click at 147,305">

59. 👁 watched, click at 88,192<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, click at 88,192">

60. 👁 watched, 0.8 s after click at 88,192<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.8 s after click at 88,192">

61. 👁 watched, click at 159,151<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, click at 159,151">

62. 👁 watched, 0.8 s after click at 159,151<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.8 s after click at 159,151">

63. 👁 watched, click at 250,377<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, click at 250,377">

64. 👁 watched, 0.8 s after click at 250,377<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.8 s after click at 250,377">

65. 👁 watched, click at 233,615<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, click at 233,615">

66. 👁 watched, 0.8 s after click at 233,615<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 0.8 s after click at 233,615">

67. 👁 watched, click at 36,78<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, click at 36,78">

68. 👁 watched, 0.8 s after click at 36,78<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.8 s after click at 36,78">

69. 👁 watched, 1.5 s after click at 36,78<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.5 s after click at 36,78">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="every kind of past feed is listed by its kind: the final screen">
