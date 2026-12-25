# WatchFeed · the same feed twice within five seconds

✅ **Holds.** After the second Feed row and Food taps, Logged read "Food at 9:15 PM" (the first feed's time) over "Already logged", though the second Feed tap was at 9:16 PM. With Logged closed, Main's Feed row still reads the first feed: "2m", spoken "Feed. Last feed, food, 2 minutes ago, at 9:15 PM", so no 9:16 feed was logged. The 2 minutes match the watch face, which read 9:17 PM. Outside this scenario: Main's time text still shows 9:16, one minute behind the face, even after reopening the app. This was seen after switching the test clock from stepped back to real time, and may come from that.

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

- New watch, starting with no feeds, with the test clock stepped at 0.85 s a step so the second feed fell within five seconds
- a food feed logged on the watch at 9:15 PM
- a second Feed row and Food tap, with the Feed tap at 9:16 PM, answered with "Already logged"
- the test clock put back on real time so that Logged could close

**Steps** (39)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 572,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 572,712">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

5. after: click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,271">

6. after: click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,484">

7. after: click at 75,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 75,712">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. after: click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,484">

10. after: click at 572,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 572,712">

11. after: click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 840,712">

12. after: click at 227,271<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,271">

13. after: wait 0.3 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 0.3 s">

14. after: click at 227,271<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,271">

15. after: click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,484">

16. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after wait 1 s">

17. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after wait 1 s">

18. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after wait 1 s">

19. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after wait 1 s">

20. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after wait 1 s">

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

33. 👁 watched, wait 5 s<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, wait 5 s">

34. 👁 watched, 4.1 s after wait 5 s<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 4.1 s after wait 5 s">

35. 👁 watched, click at 225,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 225,712">

36. 👁 watched, 1.1 s after click at 225,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 225,712">

37. 👁 watched, click at 227,430<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 227,430">

38. 👁 watched, 1.1 s after click at 227,430<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 227,430">

39. 👁 watched, 2.1 s after click at 227,430<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after click at 227,430">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="the same feed twice within five seconds: the final screen">
