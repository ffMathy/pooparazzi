# WatchFeed · the same feed twice within five seconds

❌ **Does not hold.** The repeat itself was right: Logged read "Food at 9:00 PM" over "Already logged", and Main's Feed row still names the first feed ("at 9:00 PM"). But once Logged had closed, with the watch's clock at 9:01, the Feed row still reads "just now" (spoken "Feed. Last feed, food, just now, at 9:00 PM"), and it stayed so over two further clock steps. The spec says it reads how long since the feed in clock minutes: "just now" within its minute, "1m" once the minute turns.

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

- a food feed logged on a new watch at 9:00 PM
- the same food feed tapped again within five seconds, shown as "Already logged"

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 695,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 695,712">

3. after: click at 572,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 572,712">

4. after: click at 695,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 695,712">

5. after: click at 227,270<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,270">

6. after: click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,484">

7. after: click at 75,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 75,712">

8. after: click at 227,270<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,270">

9. after: click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,484">

10. after: click at 572,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 572,712">

11. after: click at 695,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 695,712">

12. after: click at 227,270<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,270">

13. after: click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,484">

14. after: click at 75,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 75,712">

15. after: click at 825,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 825,712">

16. after: click at 825,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 825,712">

17. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 825,712">

18. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 825,712">

19. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 825,712">

20. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 825,712">

21. 👁 watched, 2.6 s after click at 825,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.6 s after click at 825,712">

22. 👁 watched, click at 825,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 825,712">

23. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 825,712">

24. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 825,712">

25. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 825,712">

26. 👁 watched, click at 825,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 825,712">

27. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 825,712">

28. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 825,712">

29. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 825,712">

30. 👁 watched, click at 825,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 825,712">

31. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 825,712">

32. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 825,712">

33. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 825,712">

34. 👁 watched, click at 825,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 825,712">

35. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 825,712">

36. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 825,712">

37. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after click at 825,712">

38. 👁 watched, click at 825,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 825,712">

39. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 825,712">

40. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 825,712">

41. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.6 s after click at 825,712">

42. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.1 s after click at 825,712">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="the same feed twice within five seconds: the final screen">
