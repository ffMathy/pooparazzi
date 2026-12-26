# WatchTime · moving a feed's time back ten minutes

✅ **Holds.** After −5m twice, Time read "Feed · −10m" over 11:20 AM, spoken "Feed, 11:20 AM, 10 minutes earlier". After Done, Logged was back reading "Food at 11:20 AM". Once Logged had closed, the Feed row reads "11m" ("Last feed, food, 11 minutes ago, at 11:20 AM") with the clock at 11:31, the minute having turned since the feed was logged at 11:30.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a feed's time back ten minutes
Given Time for a food feed logged just now
When the parent taps −5m twice and Done
Then Time read "Feed · −10m" over the time 10 minutes ago, spoken "Feed," that time ", 10 minutes earlier"
And Logged is back reading "Food at" the time 10 minutes ago
And once Logged has closed, the Feed row reads the clock minutes since the moved time ("10m" right then, "11m" once the minute turns)
```

**Test data**

- a watch reset with New watch
- a food feed logged on the watch at 11:30 AM, moved back to 11:20 AM

**Steps** (39)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,271">

4. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,271">

5. 👁 watched, click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 227,484">

6. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.5 s after click at 227,484">

7. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.9 s after click at 227,484">

8. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 227,484">

9. after: click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,271">

10. after: click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 840,712">

11. after: click at 572,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 572,712">

12. after: click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 840,712">

13. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 227,271">

14. 👁 watched, click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 227,484">

15. 👁 watched, 0.7 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.7 s after click at 227,484">

16. 👁 watched, click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 950,712">

17. after: click at 227,271<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,271">

18. after: click at 227,382<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,382">

19. after: click at 155,324<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 155,324">

20. after: wait 1 s<br>
   <img src="step-20.png" width="512" alt="step 20: after: wait 1 s">

21. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 227,508">

22. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 227,508">

23. 👁 watched, click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 840,712">

24. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 840,712">

25. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 840,712">

26. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 840,712">

27. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 4.1 s after click at 840,712">

28. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 5.1 s after click at 840,712">

29. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 6.1 s after click at 840,712">

30. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 7.1 s after click at 840,712">

31. 👁 watched, click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 840,712">

32. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 840,712">

33. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 840,712">

34. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 3.1 s after click at 840,712">

35. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 4.1 s after click at 840,712">

36. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 5.1 s after click at 840,712">

37. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 6.1 s after click at 840,712">

38. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 7.1 s after click at 840,712">

39. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="moving a feed's time back ten minutes: the final screen">
