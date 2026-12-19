# StatisticsChart · Sleep's chart stacks night and day

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Sleep's chart stacks night and day
Given on each of the last four days a sleep from 12:00 PM to 1:30 PM and another from 9:00 PM to 11:00 PM
When the parent opens Statistics, then taps Sleep
Then Sleep reads "3h 30m"
And the legend reads "By night 2h 00m" and "By day 1h 30m"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (60)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: click at 65,124<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 65,124">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: click at 237,256<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 237,256">

10. after: click at 159,224<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,224">

11. after: click at 159,151<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,151">

12. after: click at 159,151<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,151">

13. after: click at 250,377<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 250,377">

14. 👁 watched, 0.6 s after click at 259,330<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 259,330">

15. 👁 watched, 1.1 s after click at 259,330<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 259,330">

16. 👁 watched, click at 246,331<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 246,331">

17. 👁 watched, 0.6 s after click at 246,331<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 246,331">

18. 👁 watched, 1.1 s after click at 246,331<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 246,331">

19. 👁 watched, click at 237,415<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 237,415">

20. after: click at 259,330<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 259,330">

21. after: click at 159,383<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 159,383">

22. after: click at 200,162<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 200,162">

23. after: click at 159,315<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 159,315">

24. after: click at 250,377<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 250,377">

25. after: click at 233,614<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 233,614">

26. after: click at 36,78<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 36,78">

27. after: click at 243,654<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 243,654">

28. after: click at 65,127<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 65,127">

29. after: click at 159,224<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 159,224">

30. after: click at 77,233<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 77,233">

31. after: click at 159,151<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 159,151">

32. after: click at 250,377<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 250,377">

33. after: click at 159,383<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 159,383">

34. after: click at 117,162<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 117,162">

35. after: click at 159,151<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 159,151">

36. after: click at 250,377<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 250,377">

37. after: wait 1 s<br>
   <img src="step-37.png" width="512" alt="step 37: after: wait 1 s">

38. after: click at 243,654<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 243,654">

39. after: click at 65,124<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 65,124">

40. after: wait 1 s<br>
   <img src="step-40.png" width="512" alt="step 40: after: wait 1 s">

41. after: click at 247,295<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 247,295">

42. after: click at 198,281<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 198,281">

43. after: click at 278,438<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 278,438">

44. after: click at 159,224<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 159,224">

45. after: click at 159,151<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 159,151">

46. after: click at 159,151<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 159,151">

47. after: click at 250,377<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 250,377">

48. 👁 watched, 0.6 s after click at 246,331<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.6 s after click at 246,331">

49. 👁 watched, 1.1 s after click at 246,331<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.1 s after click at 246,331">

50. 👁 watched, click at 247,454<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 247,454">

51. after: click at 246,331<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 246,331">

52. after: click at 198,281<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 198,281">

53. after: click at 278,438<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 278,438">

54. after: click at 159,383<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 159,383">

55. after: click at 200,162<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 200,162">

56. after: click at 159,315<br>
   <img src="step-56.png" width="512" alt="step 56: after: click at 159,315">

57. after: click at 250,377<br>
   <img src="step-57.png" width="512" alt="step 57: after: click at 250,377">

58. after: click at 233,614<br>
   <img src="step-58.png" width="512" alt="step 58: after: click at 233,614">

59. after: wait 1 s<br>
   <img src="step-59.png" width="512" alt="step 59: after: wait 1 s">

60. after: click at 36,78<br>
   <img src="step-60.png" width="512" alt="step 60: after: click at 36,78">

**The screen it ended on**, after: click at 243,654

<img src="final.png" width="512" alt="Sleep's chart stacks night and day: the final screen">
