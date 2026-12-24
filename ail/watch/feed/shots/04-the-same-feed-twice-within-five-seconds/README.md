# WatchFeed · the same feed twice within five seconds

✅ **Holds.** Tapping the Feed row and Food again within five seconds showed Logged reading "Food at 12:10 PM" over "Already logged". The phone's History lists only one 12:10 PM food feed, so no second feed was logged. With Logged closed, Main's Feed row still reads the first feed: "3m" at 12:13, spoken "Feed. Last feed, food, 3 minutes ago, at 12:10 PM", which matches the clock minutes since 12:10.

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

- a food feed logged on the watch at 12:10 PM, the first feed, with the app's clock set to 0.85 s a step
- a second Feed + Food try within five seconds of it, which logged nothing
- a 12:08 PM food feed already in the phone's History from before this scenario

**Steps** (35)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 912,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 912,712">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. after: wait 0.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 0.5 s">

8. after: wait 0.3 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.3 s">

9. after: wait 0.2 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.2 s">

10. after: wait 0.1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.1 s">

11. after: wait 0.1 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 0.1 s">

12. after: wait 0.1 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.1 s">

13. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after wait 1 s">

14. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after wait 1 s">

15. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after wait 1 s">

16. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 4.1 s after wait 1 s">

17. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 5.1 s after wait 1 s">

18. 👁 watched, click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 950,712">

19. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 950,712">

20. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 950,712">

21. 👁 watched, click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 840,712">

22. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 840,712">

23. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 840,712">

24. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 840,712">

25. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 4.1 s after click at 840,712">

26. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 5.1 s after click at 840,712">

27. 👁 watched, click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 840,712">

28. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 840,712">

29. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 840,712">

30. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.1 s after click at 840,712">

31. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 4.1 s after click at 840,712">

32. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 5.1 s after click at 840,712">

33. 👁 watched, click at 494,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 494,712">

34. after: wait 1 s<br>
   <img src="step-34.png" width="512" alt="step 34: after: wait 1 s">

35. after: click at 204,27<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 204,27">

**The screen it ended on**, after: click at 912,712

<img src="final.png" width="512" alt="the same feed twice within five seconds: the final screen">
