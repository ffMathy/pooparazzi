# WokenByLog · a log that ended the sleep over half an hour ago says nothing

✅ **Holds.** With notifications allowed and a sleep running since 11:54 AM, Food was logged at 12:09 PM (35 minutes back from 12:44 PM). Home then showed the sleep ended at the feed's time (awake since 12:09 PM, 15m sleep), and the shade, opened at 12:45 PM and watched for 3 seconds, says "No notifications".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a log that ended the sleep over half an hour ago says nothing
Given notifications allowed, and a sleep started 50 minutes ago
When the parent logs Food nudged 35 minutes back
Then the sleep ends at the feed's time, and the shade shows no notification
```

**Test data**

- typed “sleep 50m to now”
- a running sleep started 50 minutes ago (Fri 25 Dec 11:54 AM)
- a Food log nudged 35 minutes back, at 12:09 PM
- Allow notifications turned on for the app

**Steps** (32)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 50m to now” at 620,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 50m to now” at 620,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 50m to now”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 50m to now”">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 52,348<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,348">

8. after: click at 52,348<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 52,348">

9. after: click at 195,348<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 195,348">

10. 👁 watched, 1.1 s after click at 159,576<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 159,576">

11. 👁 watched, 2.1 s after click at 159,576<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 159,576">

12. 👁 watched, click at 258,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 258,712">

13. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 258,712">

14. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 258,712">

15. 👁 watched, click at 159,143<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 159,143">

16. after: click at 159,576<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 159,576">

17. after: click at 359,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 359,712">

18. after: click at 258,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 258,712">

19. after: click at 159,143<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 159,143">

20. after: click at 281,116<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 281,116">

21. after: click at 53,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 53,712">

22. after: click at 53,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 53,712">

23. after: click at 85,553<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 85,553">

24. after: click at 52,348<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 52,348">

25. after: click at 52,348<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 52,348">

26. after: click at 195,348<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 195,348">

27. 👁 watched, 1.1 s after click at 159,576<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 159,576">

28. 👁 watched, 2.1 s after click at 159,576<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 159,576">

29. 👁 watched, click at 258,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 258,712">

30. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 258,712">

31. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after click at 258,712">

32. 👁 watched, 3.1 s after click at 258,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.1 s after click at 258,712">

**The screen it ended on**, after: click at 159,576

<img src="final.png" width="512" alt="a log that ended the sleep over half an hour ago says nothing: the final screen">
