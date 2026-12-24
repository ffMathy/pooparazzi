# WatchFeed · the same feed twice within five seconds

✅ **Holds.** Tapping the Feed row and Food again within five seconds showed Logged with "Food at 7:55 AM" over "Already logged". Once Logged closed, Main's Feed row still read the first feed: "1m", then "2m" at 7:57, spoken "Feed. Last feed, food, 2 minutes ago, at 7:55 AM", which is the right count in clock minutes. Main's own time text stayed at 7:55 for a while after the test clock was returned to real time, but the watch face read 7:57 AM and Main reads 7:57 now.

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

- a new watch with no feeds, its clock slowed to a step per action so both feeds fell within five seconds
- a food feed logged on the watch at 7:55 AM
- a second Feed and Food tap about 3.4 seconds later, answered with "Already logged"

**Steps** (36)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 0.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.5 s">

5. after: wait 0.3 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.3 s">

6. after: click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,271">

7. after: click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,484">

8. 👁 watched, 0.9 s after wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.9 s after wait 1 s">

9. 👁 watched, 1.7 s after wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.7 s after wait 1 s">

10. 👁 watched, 2.5 s after wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.5 s after wait 1 s">

11. 👁 watched, 3.3 s after wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.3 s after wait 1 s">

12. 👁 watched, click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 840,712">

13. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 840,712">

14. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 840,712">

15. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 840,712">

16. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 840,712">

17. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 840,712">

18. 👁 watched, click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 840,712">

19. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 840,712">

20. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 840,712">

21. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 840,712">

22. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 840,712">

23. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after click at 840,712">

24. 👁 watched, wait 1.5 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, wait 1.5 s">

25. 👁 watched, 1.1 s after wait 1.5 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after wait 1.5 s">

26. 👁 watched, 2.1 s after wait 1.5 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after wait 1.5 s">

27. 👁 watched, wait 1 s<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, wait 1 s">

28. 👁 watched, click at 225,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 225,712">

29. 👁 watched, 0.6 s after click at 225,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 225,712">

30. 👁 watched, 1.1 s after click at 225,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 225,712">

31. 👁 watched, 1.6 s after click at 225,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.6 s after click at 225,712">

32. 👁 watched, click at 227,430<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 227,430">

33. 👁 watched, 0.6 s after click at 227,430<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 227,430">

34. 👁 watched, 1.1 s after click at 227,430<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,430">

35. 👁 watched, 1.6 s after click at 227,430<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 227,430">

36. 👁 watched, 2.1 s after click at 227,430<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 227,430">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="the same feed twice within five seconds: the final screen">
