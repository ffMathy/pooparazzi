# StatisticsScreen · averages per day over the last 30 days

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: averages per day over the last 30 days
Given on each of the last four days a feed at 8:00 AM, a Bottle at 11:00 AM, a pee diaper at 9:00 AM (with Poop too four and two days ago) and a sleep from 12:00 PM to 1:30 PM
When the parent opens Statistics
Then the range reads "Last 30 days", spoken with its first and last day and "3 of 30 days logged"
And Feeds reads "2.0", Pee "1.0", Poop "0.3" and Sleep "1h 30m", spoken "Feeds. Last 30 days: 2.0 a day." and so on
And the footnote begins "Averages count whole days up to yesterday."
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (55)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 26,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 26,26">

6. after: click at 85,552<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,552">

7. after: click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,641">

8. after: click at 204,26<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 204,26">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. after: click at 159,298<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,298">

11. after: click at 259,202<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 259,202">

12. after: click at 247,326<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 247,326">

13. after: click at 120,281<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 120,281">

14. after: click at 278,438<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 278,438">

15. after: click at 129,256<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 129,256">

16. after: click at 88,274<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 88,274">

17. after: click at 159,151<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 159,151">

18. after: click at 252,49<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 252,49">

19. after: click at 250,376<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 250,376">

20. after: click at 233,614<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 233,614">

21. after: wait 1 s<br>
   <img src="step-21.png" width="512" alt="step 21: after: wait 1 s">

22. after: click at 36,78<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 36,78">

23. after: click at 36,78<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 36,78">

24. after: click at 36,78<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 36,78">

25. after: click at 36,78<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 36,78">

26. after: wait 1 s<br>
   <img src="step-26.png" width="512" alt="step 26: after: wait 1 s">

27. after: click at 159,204<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 159,204">

28. after: click at 146,305<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 146,305">

29. after: click at 117,162<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 117,162">

30. after: click at 159,151<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 159,151">

31. after: click at 252,49<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 252,49">

32. after: click at 250,376<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 250,376">

33. after: click at 233,614<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 233,614">

34. after: click at 243,654<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 243,654">

35. after: click at 253,124<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 253,124">

36. after: wait 1 s<br>
   <img src="step-36.png" width="512" alt="step 36: after: wait 1 s">

37. after: click at 77,233<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 77,233">

38. after: click at 159,151<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 159,151">

39. after: click at 252,49<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 252,49">

40. after: click at 250,376<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 250,376">

41. after: click at 87,362<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 87,362">

42. after: click at 232,362<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 232,362">

43. after: click at 233,614<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 233,614">

44. after: wait 1 s<br>
   <img src="step-44.png" width="512" alt="step 44: after: wait 1 s">

45. after: click at 243,654<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 243,654">

46. after: click at 66,126<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 66,126">

47. after: click at 146,224<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 146,224">

48. after: click at 159,151<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 159,151">

49. after: click at 159,151<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 159,151">

50. after: click at 250,376<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 250,376">

51. after: click at 146,383<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 146,383">

52. after: click at 200,162<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 200,162">

53. after: click at 159,316<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 159,316">

54. after: click at 250,376<br>
   <img src="step-54.png" width="512" alt="step 54: after: click at 250,376">

55. after: click at 233,614<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 233,614">

**The screen it ended on**, after: click at 283,78

<img src="final.png" width="512" alt="averages per day over the last 30 days: the final screen">
