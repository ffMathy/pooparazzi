# TypicalDay · the usual time between feeds and the usual sleep

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the usual time between feeds and the usual sleep
Given on each of the last four days a feed at 8:00 AM and at 11:00 AM, and a sleep from 12:00 PM to 1:30 PM
When the parent opens Statistics
Then "Typical day" reads "Last 30 days", "By day" and "By night"
And "Between feeds" reads "3h 00m" over "3h 00m–3h 00m" by day and "–" by night
And "Sleep" reads "1h 30m" over "1h 30m–1h 30m" by day and "–" by night, and "Between diapers" and "Awake" read "–"
And "Between feeds" is spoken "Between feeds. By day: about 3 hours, usually 3 hours to 3 hours. By night: not logged."
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (52)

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

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: click at 259,252<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 259,252">

10. after: click at 237,337<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 237,337">

11. after: click at 146,305<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 146,305">

12. after: click at 87,274<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 87,274">

13. after: click at 159,151<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,151">

14. after: click at 252,50<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 252,50">

15. after: click at 250,377<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 250,377">

16. after: click at 233,614<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 233,614">

17. after: click at 36,78<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 36,78">

18. after: click at 243,654<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 243,654">

19. after: click at 146,310<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 146,310">

20. after: click at 117,162<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 117,162">

21. after: click at 159,151<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 159,151">

22. after: click at 252,50<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 252,50">

23. after: click at 250,377<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 250,377">

24. after: click at 233,614<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 233,614">

25. after: wait 1 s<br>
   <img src="step-25.png" width="512" alt="step 25: after: wait 1 s">

26. after: click at 243,654<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 243,654">

27. after: click at 52,126<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 52,126">

28. after: click at 146,224<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 146,224">

29. after: click at 159,151<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 159,151">

30. after: click at 159,150<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 159,150">

31. after: click at 250,377<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 250,377">

32. after: click at 146,383<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 146,383">

33. after: click at 200,162<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 200,162">

34. after: click at 159,316<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 159,316">

35. after: click at 250,377<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 250,377">

36. after: click at 233,614<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 233,614">

37. after: click at 243,654<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 243,654">

38. after: click at 250,252<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 250,252">

39. after: click at 247,376<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 247,376">

40. after: click at 198,281<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 198,281">

41. after: click at 278,438<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 278,438">

42. after: click at 146,305<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 146,305">

43. after: click at 87,274<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 87,274">

44. after: click at 159,151<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 159,151">

45. after: click at 252,50<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 252,50">

46. after: click at 250,377<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 250,377">

47. after: click at 233,614<br>
   <img src="step-47.png" width="512" alt="step 47: after: click at 233,614">

48. after: wait 1 s<br>
   <img src="step-48.png" width="512" alt="step 48: after: wait 1 s">

49. after: wait 1 s<br>
   <img src="step-49.png" width="512" alt="step 49: after: wait 1 s">

50. after: click at 249,252<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 249,252">

51. after: click at 247,376<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 247,376">

52. after: click at 198,281<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 198,281">

**The screen it ended on**, after: click at 278,438

<img src="final.png" width="512" alt="the usual time between feeds and the usual sleep: the final screen">
