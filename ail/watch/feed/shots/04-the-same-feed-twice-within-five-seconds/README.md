# WatchFeed · the same feed twice within five seconds

✅ **Holds.** Tapping the Feed row and Food again within five seconds gave Logged "Food at 5:55 AM" (the first feed's time) over "Already logged". Once Logged closed, Main at 5:56 shows the Feed row as "1m", read as "Feed. Last feed, food, 1 minute ago, at 5:55 AM": still the first feed, in clock minutes, with no second feed shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same feed twice within five seconds
Given a food feed logged on the watch two seconds ago
When the parent taps the Feed row and Food again
Then Logged reads "Food at" the first feed's time over "Already logged", and no second feed is logged
And once Logged has closed, Main's Feed row still reads the first feed, how long since it in clock minutes ("just now" within its minute, "1m" once the minute turns)
```

**Test data**

- a new watch with no feeds, its clock stepped at 0.85 s a step so the second feed fell within five seconds
- a food feed logged on the watch at 5:55 AM
- a second Feed row and Food tap within five seconds, answered with "Already logged"

**Steps** (41)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 841,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 841,712">

4. after: wait 0.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.5 s">

5. after: wait 0.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.5 s">

6. after: click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,271">

7. after: click at 227,271<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,271">

8. after: click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,484">

9. after: click at 572,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 572,712">

10. after: click at 841,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 841,712">

11. after: click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,271">

12. after: click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,484">

13. after: click at 75,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 75,712">

14. after: wait 0.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 0.5 s">

15. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.5 s after click at 227,484">

16. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.9 s after click at 227,484">

17. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.3 s after click at 227,484">

18. 👁 watched, 1.7 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.7 s after click at 227,484">

19. 👁 watched, wait 1 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, wait 1 s">

20. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after wait 1 s">

21. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after wait 1 s">

22. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.1 s after wait 1 s">

23. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 4.1 s after wait 1 s">

24. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 5.1 s after wait 1 s">

25. 👁 watched, click at 841,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 841,712">

26. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 841,712">

27. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 841,712">

28. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 3.1 s after click at 841,712">

29. 👁 watched, 4.1 s after click at 841,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 4.1 s after click at 841,712">

30. 👁 watched, 5.1 s after click at 841,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 5.1 s after click at 841,712">

31. 👁 watched, 6.1 s after click at 841,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 6.1 s after click at 841,712">

32. 👁 watched, 7.1 s after click at 841,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 7.1 s after click at 841,712">

33. 👁 watched, click at 841,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 841,712">

34. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 841,712">

35. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after click at 841,712">

36. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.1 s after click at 841,712">

37. 👁 watched, 4.1 s after click at 841,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 4.1 s after click at 841,712">

38. 👁 watched, 5.1 s after click at 841,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 5.1 s after click at 841,712">

39. 👁 watched, 6.1 s after click at 841,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 6.1 s after click at 841,712">

40. 👁 watched, 7.1 s after click at 841,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 7.1 s after click at 841,712">

41. 👁 watched, 8.1 s after click at 841,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 8.1 s after click at 841,712">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="the same feed twice within five seconds: the final screen">
