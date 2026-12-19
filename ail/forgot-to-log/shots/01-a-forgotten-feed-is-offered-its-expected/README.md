# ForgotToLog · a forgotten feed is offered its expected time

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a forgotten feed is offered its expected time
Given feeds 30 minutes apart at about this time of day, three on each of the two days before today and two on the day before those, and Food logged an hour ago
When the parent taps Feed
Then under the nudges the sheet offers "Expected" with the time 30 minutes after that feed, to the nearest 5 minutes, not picked
And the Diaper sheet offers no Expected
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (59)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,27">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: click at 259,252<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 259,252">

8. after: click at 247,376<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 247,376">

9. after: click at 159,281<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,281">

10. after: click at 278,438<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 278,438">

11. after: click at 233,614<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 233,614">

12. after: wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1 s">

13. after: click at 36,78<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 36,78">

14. after: click at 36,78<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 36,78">

15. after: click at 36,78<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 36,78">

16. after: click at 243,654<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 243,654">

17. after: click at 146,308<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 146,308">

18. after: click at 230,191<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 230,191">

19. after: click at 159,315<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 159,315">

20. after: click at 250,377<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 250,377">

21. after: click at 233,614<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 233,614">

22. after: wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: after: wait 1 s">

23. after: click at 283,78<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 283,78">

24. after: click at 243,654<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 243,654">

25. after: click at 124,367<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 124,367">

26. after: click at 124,364<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 124,364">

27. after: click at 124,364<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 124,364">

28. after: click at 233,614<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 233,614">

29. after: click at 243,654<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 243,654">

30. after: click at 146,305<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 146,305">

31. after: click at 230,191<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 230,191">

32. after: click at 159,315<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 159,315">

33. after: click at 250,377<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 250,377">

34. after: click at 233,614<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 233,614">

35. after: wait 1 s<br>
   <img src="step-35.png" width="512" alt="step 35: after: wait 1 s">

36. after: click at 243,654<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 243,654">

37. after: click at 146,308<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 146,308">

38. after: click at 241,233<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 241,233">

39. after: click at 159,315<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 159,315">

40. after: click at 250,377<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 250,377">

41. after: click at 233,614<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 233,614">

42. after: click at 283,78<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 283,78">

43. after: click at 243,654<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 243,654">

44. after: click at 146,308<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 146,308">

45. after: click at 230,191<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 230,191">

46. after: click at 159,315<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 159,315">

47. after: click at 250,377<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 250,377">

48. after: click at 233,614<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 233,614">

49. after: click at 243,654<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 243,654">

50. after: click at 52,364<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 52,364">

51. after: click at 124,364<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 124,364">

52. after: click at 233,614<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 233,614">

53. after: click at 243,654<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 243,654">

54. after: click at 146,305<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 146,305">

55. after: click at 241,233<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 241,233">

56. after: click at 159,315<br>
   <img src="step-56.png" width="512" alt="step 56: after: click at 159,315">

57. after: click at 250,377<br>
   <img src="step-57.png" width="512" alt="step 57: after: click at 250,377">

58. after: wait 1 s<br>
   <img src="step-58.png" width="512" alt="step 58: after: wait 1 s">

59. after: click at 26,26<br>
   <img src="step-59.png" width="512" alt="step 59: after: click at 26,26">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
