# SinceRows · while asleep the first row is the last feed

✅ **Holds.** With the sleep running, the first row read "Last fed" over "15m · 7:36 PM" right after the sleep started, and "16m · 7:36 PM" once the minute turned. Tapping the row opened "Edit feed", Today · Fri 25 Dec, with Time 7:36 PM, which is the logged feed's time (Fri 25 Dec 19:36).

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
- a feed with just the time, logged 15 minutes ago (7:36 PM, now 7:51 PM) on a freshly installed US phone
- a sleep started now (7:51 PM) with the app's sleep button, still running

**Steps** (39)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 600,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 600,489">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “feed 15m” at 600,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 600,497">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,641">

8. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,641">

9. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 160,641">

10. 👁 watched, click at 159,378<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,378">

11. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 159,378">

12. 👁 watched, click at 234,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 234,647">

13. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 234,647">

14. 👁 watched, click at 159,311<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 159,311">

15. 👁 watched, 1.1 s after click at 159,311<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 159,311">

16. 👁 watched, click at 359,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 359,712">

17. 👁 watched, 5.1 s after click at 359,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 5.1 s after click at 359,712">

18. 👁 watched, click at 710,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 710,712">

19. after: click at 359,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 359,712">

20. 👁 watched, 1.2 s after click at 160,641<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.2 s after click at 160,641">

21. 👁 watched, click at 830,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 830,712">

22. 👁 watched, 0.8 s after click at 830,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.8 s after click at 830,712">

23. 👁 watched, click at 159,378<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 159,378">

24. 👁 watched, 0.8 s after click at 159,378<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.8 s after click at 159,378">

25. 👁 watched, click at 234,647<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 234,647">

26. 👁 watched, 0.8 s after click at 234,647<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.8 s after click at 234,647">

27. 👁 watched, click at 710,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 710,712">

28. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 710,712">

29. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 710,712">

30. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.1 s after click at 710,712">

31. 👁 watched, 4.1 s after click at 710,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 4.1 s after click at 710,712">

32. 👁 watched, click at 710,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 710,712">

33. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 710,712">

34. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.1 s after click at 710,712">

35. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 3.1 s after click at 710,712">

36. 👁 watched, 4.1 s after click at 710,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 4.1 s after click at 710,712">

37. 👁 watched, click at 159,311<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 159,311">

38. 👁 watched, 1.1 s after click at 159,311<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 159,311">

39. 👁 watched, 2.1 s after click at 159,311<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after click at 159,311">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
