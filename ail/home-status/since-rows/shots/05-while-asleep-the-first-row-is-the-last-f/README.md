# SinceRows · while asleep the first row is the last feed

✅ **Holds.** With a feed at 8:41 PM and a sleep started at 8:56 PM, the first row read "Last fed" over "15m · 8:41 PM", then "16m · 8:41 PM" once the minute turned. Tapping it opened "Edit feed" (Today · Thu 24 Dec) with the time 8:41 PM, the feed's time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: while asleep the first row is the last feed
Given a feed logged 15 minutes ago with Just the time, then a sleep started now
Then the first row reads "Last fed" over the clock minutes since the feed ("15m" right then, "16m" once the minute turns), " · " and the feed's time
And tapping it opens "Edit feed" at the feed's time
```

**Test data**

- typed “feed 15m”
- a feed with just the time, logged 15 minutes ago (Thu 24 Dec, 8:41 PM), through the Logs box on a new US install
- a running sleep started at 8:56 PM with the app's sleep button

**Steps** (52)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 630,490">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “feed 15m”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m”">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 159,641">

7. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 159,641">

8. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 159,641">

9. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 159,641">

10. 👁 watched, 2.6 s after click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.6 s after click at 159,641">

11. 👁 watched, click at 159,378<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,378">

12. 👁 watched, 0.6 s after click at 159,378<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 159,378">

13. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,378">

14. 👁 watched, 1.6 s after click at 159,378<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 159,378">

15. 👁 watched, click at 234,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 234,647">

16. after: click at 159,641<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 159,641">

17. 👁 watched, 0.6 s after click at 159,311<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 159,311">

18. 👁 watched, 1.1 s after click at 159,311<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 159,311">

19. 👁 watched, 1.6 s after click at 159,311<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 159,311">

20. 👁 watched, click at 359,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 359,712">

21. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.2 s after click at 359,712">

22. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 4.2 s after click at 359,712">

23. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 6.2 s after click at 359,712">

24. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 8.1 s after click at 359,712">

25. 👁 watched, click at 710,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 710,712">

26. after: click at 159,311<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 159,311">

27. 👁 watched, 0.8 s after click at 159,641<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.8 s after click at 159,641">

28. 👁 watched, 1.3 s after click at 159,641<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.3 s after click at 159,641">

29. 👁 watched, 1.9 s after click at 159,641<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.9 s after click at 159,641">

30. 👁 watched, 2.5 s after click at 159,641<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.5 s after click at 159,641">

31. 👁 watched, click at 159,378<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 159,378">

32. 👁 watched, 0.6 s after click at 159,378<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 159,378">

33. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 159,378">

34. 👁 watched, 1.6 s after click at 159,378<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 159,378">

35. 👁 watched, click at 234,647<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 234,647">

36. 👁 watched, 0.6 s after click at 234,647<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 234,647">

37. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 234,647">

38. 👁 watched, 1.6 s after click at 234,647<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.6 s after click at 234,647">

39. 👁 watched, click at 710,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 710,712">

40. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 710,712">

41. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.1 s after click at 710,712">

42. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 3.1 s after click at 710,712">

43. 👁 watched, 4.1 s after click at 710,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 4.1 s after click at 710,712">

44. 👁 watched, click at 710,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 710,712">

45. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 710,712">

46. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 2.1 s after click at 710,712">

47. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 3.1 s after click at 710,712">

48. 👁 watched, 4.1 s after click at 710,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 4.1 s after click at 710,712">

49. 👁 watched, click at 159,311<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 159,311">

50. 👁 watched, 1.1 s after click at 159,311<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 159,311">

51. 👁 watched, 2.1 s after click at 159,311<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 2.1 s after click at 159,311">

52. 👁 watched, 3.1 s after click at 159,311<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 3.1 s after click at 159,311">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
