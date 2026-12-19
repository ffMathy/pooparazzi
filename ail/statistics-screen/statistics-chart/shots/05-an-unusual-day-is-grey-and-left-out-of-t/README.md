# StatisticsChart · an unusual day is grey and left out of the average

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an unusual day is grey and left out of the average
Given sleeps from 12:00 PM to 1:30 PM on each of the last five days, and another from 3:00 PM to 7:00 PM yesterday
When the parent opens Sleep
Then Sleep reads "1h 30m"
And the chart shows "Unusual day" and "Grey bars are days unlike the others, such as a half-logged day. They are left out of the average."
And it is spoken with "1 day unlike the others is left out of the average."
And pressing yesterday's bar reads yesterday's short date, "· 5h 30m · Unusual"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (58)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: click at 65,124<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 65,124">

8. after: click at 259,171<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 259,171">

9. after: click at 247,295<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 247,295">

10. after: click at 41,281<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 41,281">

11. after: click at 80,281<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 80,281">

12. after: click at 278,438<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 278,438">

13. after: click at 159,225<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,225">

14. after: click at 159,151<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,151">

15. after: click at 158,151<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 158,151">

16. after: click at 250,377<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 250,377">

17. after: click at 259,330<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 259,330">

18. after: click at 247,454<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 247,454">

19. after: click at 80,281<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 80,281">

20. after: click at 278,438<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 278,438">

21. after: click at 159,384<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 159,384">

22. after: click at 200,162<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 200,162">

23. after: click at 158,315<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 158,315">

24. after: click at 250,377<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 250,377">

25. after: click at 233,615<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 233,615">

26. after: wait 1 s<br>
   <img src="step-26.png" width="512" alt="step 26: after: wait 1 s">

27. after: click at 36,78<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 36,78">

28. after: click at 36,78<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 36,78">

29. after: click at 36,78<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 36,78">

30. after: click at 36,78<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 36,78">

31. after: click at 36,78<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 36,78">

32. after: click at 283,78<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 283,78">

33. after: wait 1.5 s<br>
   <img src="step-33.png" width="512" alt="step 33: after: wait 1.5 s">

34. after: click at 65,124<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 65,124">

35. after: click at 159,225<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 159,225">

36. after: click at 159,151<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 159,151">

37. after: click at 250,377<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 250,377">

38. after: click at 159,384<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 159,384">

39. after: click at 200,162<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 200,162">

40. after: click at 158,315<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 158,315">

41. after: click at 250,377<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 250,377">

42. after: click at 233,615<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 233,615">

43. after: click at 283,78<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 283,78">

44. after: click at 243,654<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 243,654">

45. after: click at 65,126<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 65,126">

46. after: click at 159,225<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 159,225">

47. after: click at 159,151<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 159,151">

48. after: click at 157,149<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 157,149">

49. after: click at 250,377<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 250,377">

50. after: click at 159,384<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 159,384">

51. after: click at 200,162<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 200,162">

52. after: click at 158,315<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 158,315">

53. after: click at 250,377<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 250,377">

54. after: click at 233,615<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 233,615">

55. after: click at 283,78<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 283,78">

56. after: click at 243,654<br>
   <img src="step-56.png" width="512" alt="step 56: after: click at 243,654">

57. after: click at 65,125<br>
   <img src="step-57.png" width="512" alt="step 57: after: click at 65,125">

58. after: click at 159,225<br>
   <img src="step-58.png" width="512" alt="step 58: after: click at 159,225">

**The screen it ended on**, after: click at 159,151

<img src="final.png" width="512" alt="an unusual day is grey and left out of the average: the final screen">
