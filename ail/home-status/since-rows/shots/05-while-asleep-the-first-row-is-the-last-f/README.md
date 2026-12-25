# SinceRows · while asleep the first row is the last feed

✅ **Holds.** While asleep since 11:32 PM, the first row read "Last fed" over "15m · 11:17 PM", then "16m · 11:17 PM" once the minute turned. Tapping it opened "Edit feed" with the time 11:17 PM, the feed's logged time.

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
- a feed with just the time, logged 15 minutes ago (Fri 25 Dec, 11:17 PM)
- a sleep started now (11:32 PM), still running

**Steps** (39)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 630,490">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “feed 15m” at 630,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 630,490">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,641">

8. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,641">

9. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 160,641">

10. 👁 watched, 3.1 s after click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 160,641">

11. 👁 watched, click at 159,378<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,378">

12. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 159,378">

13. 👁 watched, click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 233,647">

14. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 233,647">

15. 👁 watched, click at 159,311<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 159,311">

16. 👁 watched, 1.1 s after click at 159,311<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,311">

17. 👁 watched, click at 710,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 710,712">

18. after: click at 359,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 359,712">

19. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.7 s after click at 359,712">

20. 👁 watched, click at 710,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 710,712">

21. after: click at 359,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 359,712">

22. 👁 watched, 1.2 s after click at 160,641<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.2 s after click at 160,641">

23. 👁 watched, click at 159,378<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 159,378">

24. 👁 watched, 0.8 s after click at 159,378<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.8 s after click at 159,378">

25. 👁 watched, click at 159,378<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 159,378">

26. 👁 watched, 0.8 s after click at 159,378<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.8 s after click at 159,378">

27. 👁 watched, click at 233,647<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 233,647">

28. 👁 watched, 0.8 s after click at 233,647<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.8 s after click at 233,647">

29. 👁 watched, click at 710,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 710,712">

30. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.6 s after click at 710,712">

31. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.1 s after click at 710,712">

32. 👁 watched, 4.6 s after click at 710,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 4.6 s after click at 710,712">

33. 👁 watched, click at 710,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 710,712">

34. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 710,712">

35. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 3.1 s after click at 710,712">

36. 👁 watched, 4.6 s after click at 710,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 4.6 s after click at 710,712">

37. 👁 watched, click at 159,311<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 159,311">

38. 👁 watched, 1.6 s after click at 159,311<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.6 s after click at 159,311">

39. 👁 watched, 3.1 s after click at 159,311<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 3.1 s after click at 159,311">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
