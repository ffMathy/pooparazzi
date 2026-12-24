# WatchFeed · the same feed twice within five seconds

✅ **Holds.** Tapping the Feed row and Food again within five seconds showed Logged reading "Food at 10:22 PM" (the first feed's time) over "Already logged", and the phone's History listed only one 10:22 PM food feed. After Logged closed, Main's Feed row still reads the first feed: it read "1m" and now "2m" at 10:24, spoken "Feed. Last feed, food, 2 minutes ago, at 10:22 PM", which matches the clock minutes since it.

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

- a food feed logged on the watch at 10:22 PM, then the Feed row and Food tapped again within five seconds with the clock in step mode
- older 10:21 PM feeds were already there from earlier scenarios

**Steps** (40)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: wait 0.6 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 0.6 s">

4. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,484">

5. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,484">

6. 👁 watched, click at 75,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 75,712">

7. 👁 watched, 0.4 s after click at 75,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.4 s after click at 75,712">

8. 👁 watched, 0.7 s after click at 75,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.7 s after click at 75,712">

9. after: click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,484">

10. after: wait 0.6 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.6 s">

11. 👁 watched, 0.7 s after click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.7 s after click at 227,484">

12. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.3 s after click at 227,484">

13. 👁 watched, 1.9 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.9 s after click at 227,484">

14. 👁 watched, wait 3 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, wait 3 s">

15. 👁 watched, 1.1 s after wait 3 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after wait 3 s">

16. 👁 watched, 2.1 s after wait 3 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after wait 3 s">

17. 👁 watched, 3.1 s after wait 3 s<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after wait 3 s">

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

24. 👁 watched, click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 840,712">

25. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 840,712">

26. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 840,712">

27. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 3.1 s after click at 840,712">

28. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 4.1 s after click at 840,712">

29. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 5.1 s after click at 840,712">

30. 👁 watched, wait 1 s<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, wait 1 s">

31. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 4.1 s after wait 1 s">

32. 👁 watched, wait 1 s<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, wait 1 s">

33. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 5.1 s after wait 1 s">

34. 👁 watched, click at 494,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 494,712">

35. after: click at 227,484<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 227,484">

36. after: wait 1.5 s<br>
   <img src="step-36.png" width="512" alt="step 36: after: wait 1.5 s">

37. 👁 watched, 0.6 s after click at 912,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 912,712">

38. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 912,712">

39. 👁 watched, 1.6 s after click at 912,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.6 s after click at 912,712">

40. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.1 s after click at 912,712">

**The screen it ended on**, after: click at 912,712

<img src="final.png" width="512" alt="the same feed twice within five seconds: the final screen">
