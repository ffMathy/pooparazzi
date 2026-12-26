# WatchFeed · the feed type screen

✅ **Holds.** Tapping the Feed row on the watch's Main at 7:46 opened Feed type, titled "Feed · 7:46 PM", over Breast, Bottle, Food and Just the time (partly below the fold, and listed by the screen reader). Right after it appeared, with the clock at 0.3 s a step, all four read "button, disabled". A tap on Breast then did nothing: Feed type stayed and Side did not open. The four now read as enabled buttons, and an earlier late tap on Breast did open Side, so they are blocked only at first.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the feed type screen
Given the watch's Main
When the parent taps the Feed row
Then Feed type reads "Feed · " and the time of the tap, over Breast, Bottle, Food and Just the time
And for half a second none of them can be tapped
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (43)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. after: click at 841,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 841,712">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. 👁 watched, 0.4 s after click at 227,264<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.4 s after click at 227,264">

6. 👁 watched, 0.7 s after click at 227,264<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.7 s after click at 227,264">

7. 👁 watched, 1 s after click at 227,264<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1 s after click at 227,264">

8. 👁 watched, 1.3 s after click at 227,264<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 227,264">

9. 👁 watched, click at 75,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 75,712">

10. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 75,712">

11. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 75,712">

12. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 75,712">

13. 👁 watched, click at 75,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 75,712">

14. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 75,712">

15. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 75,712">

16. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 75,712">

17. 👁 watched, double-click at 227,270<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, double-click at 227,270">

18. 👁 watched, 0.4 s after double-click at 227,270<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.4 s after double-click at 227,270">

19. 👁 watched, 0.7 s after double-click at 227,270<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.7 s after double-click at 227,270">

20. 👁 watched, 1 s after double-click at 227,270<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1 s after double-click at 227,270">

21. 👁 watched, 1.3 s after double-click at 227,270<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.3 s after double-click at 227,270">

22. 👁 watched, 1.6 s after double-click at 227,270<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after double-click at 227,270">

23. 👁 watched, 1.9 s after double-click at 227,270<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.9 s after double-click at 227,270">

24. 👁 watched, 2.2 s after double-click at 227,270<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.2 s after double-click at 227,270">

25. 👁 watched, 2.5 s after double-click at 227,270<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.5 s after double-click at 227,270">

26. 👁 watched, 2.8 s after double-click at 227,270<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.8 s after double-click at 227,270">

27. 👁 watched, click at 841,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 841,712">

28. after: click at 227,264<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 227,264">

29. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 75,712">

30. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 75,712">

31. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.6 s after click at 75,712">

32. 👁 watched, click at 75,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 75,712">

33. 👁 watched, 0.6 s after click at 75,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 75,712">

34. 👁 watched, 1.1 s after click at 75,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 75,712">

35. 👁 watched, 1.6 s after click at 75,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 75,712">

36. 👁 watched, click at 227,270<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 227,270">

37. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 227,270">

38. 👁 watched, 1.1 s after click at 227,270<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 227,270">

39. 👁 watched, 1.6 s after click at 227,270<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.6 s after click at 227,270">

40. 👁 watched, click at 227,264<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 227,264">

41. 👁 watched, 0.6 s after click at 227,264<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 227,264">

42. 👁 watched, 1.1 s after click at 227,264<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 227,264">

43. 👁 watched, 1.6 s after click at 227,264<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.6 s after click at 227,264">

**The screen it ended on**, after: click at 75,712

<img src="final.png" width="512" alt="the feed type screen: the final screen">
