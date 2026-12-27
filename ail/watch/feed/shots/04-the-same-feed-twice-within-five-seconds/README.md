# WatchFeed · the same feed twice within five seconds

✅ **Holds.** With the clock stepped, tapping the Feed row and Food again right after the first food feed showed Logged reading "Food at 12:22 AM" over "Already logged". Once Logged had closed, Main's Feed row still read the first feed: "Last feed, food, 1 minute ago, at 12:22 AM" at 12:23. The phone's History now shows only one Food at 12:22 AM, so no second feed was logged; the Food at 12:21 AM and the untyped Feed at 12:22 AM match the earlier scenarios.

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

- a food feed logged on the watch at 12:22 AM, then the Feed row and Food tapped again within five seconds of app time
- already there, apparently from earlier scenarios: a food feed at 12:21 AM and an untyped feed at 12:22 AM

**Steps** (38)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,484">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,271">

7. after: click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,484">

8. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after wait 1 s">

9. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after wait 1 s">

10. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after wait 1 s">

11. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.1 s after wait 1 s">

12. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 5.1 s after wait 1 s">

13. 👁 watched, 6.1 s after wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 6.1 s after wait 1 s">

14. 👁 watched, 7.1 s after wait 1 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 7.1 s after wait 1 s">

15. 👁 watched, click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 950,712">

16. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 950,712">

17. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 950,712">

18. 👁 watched, click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 840,712">

19. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 840,712">

20. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 840,712">

21. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.1 s after click at 840,712">

22. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 4.1 s after click at 840,712">

23. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 5.1 s after click at 840,712">

24. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 6.1 s after click at 840,712">

25. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 7.1 s after click at 840,712">

26. 👁 watched, click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 840,712">

27. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 840,712">

28. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 840,712">

29. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 3.1 s after click at 840,712">

30. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 4.1 s after click at 840,712">

31. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 5.1 s after click at 840,712">

32. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 6.1 s after click at 840,712">

33. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 7.1 s after click at 840,712">

34. 👁 watched, click at 494,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 494,712">

35. 👁 watched, 1.2 s after click at 494,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.2 s after click at 494,712">

36. 👁 watched, click at 204,26<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 204,26">

37. 👁 watched, 1.1 s after click at 204,26<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 204,26">

38. 👁 watched, 2.1 s after click at 204,26<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.1 s after click at 204,26">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="the same feed twice within five seconds: the final screen">
