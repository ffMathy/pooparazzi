# StatisticsScreen · changing the range

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: changing the range
Given the same four days
When the parent taps the range, then Last 7 days
Then the menu offered Last 7 days, Last 30 days, Last 90 days, All days and "Choose dates…"
And the range reads "Last 7 days", spoken with its first and last day and "3 of 7 days logged"
And All days is spoken with the first counted day and yesterday, and no days-logged count
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (60)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

6. after: click at 264,322<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 264,322">

7. after: click at 204,26<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 204,26">

8. after: click at 243,654<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 243,654">

9. after: click at 259,256<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 259,256">

10. after: click at 246,376<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 246,376">

11. after: click at 120,281<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 120,281">

12. after: click at 277,438<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 277,438">

13. after: click at 146,305<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 146,305">

14. after: click at 252,50<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 252,50">

15. after: click at 87,274<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 87,274">

16. after: click at 159,151<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 159,151">

17. after: click at 250,377<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 250,377">

18. after: click at 233,614<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 233,614">

19. after: wait 1 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 1 s">

20. after: click at 36,78<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 36,78">

21. after: click at 36,78<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 36,78">

22. after: click at 36,78<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 36,78">

23. after: click at 36,78<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 36,78">

24. after: click at 243,654<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 243,654">

25. after: click at 159,208<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 159,208">

26. after: click at 146,305<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 146,305">

27. after: click at 252,50<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 252,50">

28. after: click at 117,162<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 117,162">

29. after: click at 159,151<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 159,151">

30. after: click at 250,377<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 250,377">

31. after: click at 233,614<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 233,614">

32. after: wait 1 s<br>
   <img src="step-32.png" width="512" alt="step 32: after: wait 1 s">

33. after: click at 243,654<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 243,654">

34. after: click at 253,127<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 253,127">

35. after: click at 87,362<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 87,362">

36. after: click at 232,362<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 232,362">

37. after: click at 146,224<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 146,224">

38. after: click at 252,50<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 252,50">

39. after: click at 77,233<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 77,233">

40. after: click at 159,151<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 159,151">

41. after: click at 250,377<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 250,377">

42. after: click at 233,614<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 233,614">

43. after: click at 243,654<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 243,654">

44. after: click at 66,127<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 66,127">

45. after: click at 146,224<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 146,224">

46. after: click at 159,151<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 159,151">

47. after: click at 159,151<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 159,151">

48. after: click at 250,377<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 250,377">

49. after: click at 146,383<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 146,383">

50. after: click at 201,162<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 201,162">

51. after: click at 159,315<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 159,315">

52. after: click at 250,377<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 250,377">

53. after: click at 233,614<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 233,614">

54. after: click at 283,78<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 283,78">

55. after: click at 243,654<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 243,654">

56. after: click at 65,209<br>
   <img src="step-56.png" width="512" alt="step 56: after: click at 65,209">

57. after: click at 146,305<br>
   <img src="step-57.png" width="512" alt="step 57: after: click at 146,305">

58. after: click at 252,50<br>
   <img src="step-58.png" width="512" alt="step 58: after: click at 252,50">

59. after: click at 87,274<br>
   <img src="step-59.png" width="512" alt="step 59: after: click at 87,274">

60. after: click at 159,151<br>
   <img src="step-60.png" width="512" alt="step 60: after: click at 159,151">

**The screen it ended on**, after: click at 250,377

<img src="final.png" width="512" alt="changing the range: the final screen">
