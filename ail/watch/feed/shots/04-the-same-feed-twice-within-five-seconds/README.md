# WatchFeed · the same feed twice within five seconds

✅ **Holds.** Tapping the Feed row and Food again right after the first food feed showed Logged reading "Food at 5:24 PM" (the first feed's time) over "Already logged". The phone's History listed exactly one Food at 5:24 PM, so no second feed was logged. With Logged closed, Main's Feed row reads "just now", spoken "Feed. Last feed, food, just now, at 5:24 PM", which is still the first feed.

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

- a new watch with no feeds, its clock stepped at 0.85 s a step
- a food feed logged on the watch at 5:24 PM
- a second Feed row and Food tap within five seconds of app time, not logged again

**Steps** (29)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 572,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 572,712">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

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

10. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 952,712">

11. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 952,712">

12. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 952,712">

13. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 952,712">

14. 👁 watched, 2.6 s after click at 952,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 952,712">

15. 👁 watched, click at 952,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 952,712">

16. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 952,712">

17. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 952,712">

18. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 952,712">

19. 👁 watched, click at 952,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 952,712">

20. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 952,712">

21. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 952,712">

22. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after click at 952,712">

23. 👁 watched, click at 952,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 952,712">

24. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 952,712">

25. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 952,712">

26. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 952,712">

27. 👁 watched, click at 494,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 494,712">

28. after: click at 952,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 952,712">

29. after: wait 1.5 s<br>
   <img src="step-29.png" width="512" alt="step 29: after: wait 1.5 s">

**The screen it ended on**, after: click at 912,712

<img src="final.png" width="512" alt="the same feed twice within five seconds: the final screen">
