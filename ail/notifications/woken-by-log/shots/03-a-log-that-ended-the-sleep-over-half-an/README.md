# WokenByLog · a log that ended the sleep over half an hour ago says nothing

✅ **Holds.** With notifications allowed and a sleep running since 8:02 AM (50 minutes ago), logging Food nudged 35 minutes back (8:52 to 8:17 AM) ended the sleep at 8:17 AM, the feed's time, as Home showed (15m sleep). The shade then says "No notifications", with no "Woke up at" notification, and stayed so while watched for 3 seconds.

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
- a running sleep started 50 minutes ago (Sat 26 Dec 08:02)
- notifications allowed for the app through the shade's Manage screen
- a Food feed logged at 8:17 AM, nudged 35 minutes back from 8:52 AM

**Steps** (36)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 50m to now” at 600,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 50m to now” at 600,489">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 50m to now” at 600,489<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 50m to now” at 600,489">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 85,553">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 52,348<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 52,348">

10. after: click at 52,348<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 52,348">

11. after: click at 195,348<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 195,348">

12. 👁 watched, 1.1 s after click at 160,576<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 160,576">

13. 👁 watched, 2.1 s after click at 160,576<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 160,576">

14. 👁 watched, click at 258,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 258,712">

15. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 258,712">

16. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 258,712">

17. 👁 watched, click at 159,143<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 159,143">

18. after: click at 160,576<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 160,576">

19. after: click at 281,116<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 281,116">

20. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.1 s after click at 359,712">

21. 👁 watched, click at 258,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 258,712">

22. after: click at 359,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 359,712">

23. after: click at 159,143<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 159,143">

24. after: click at 281,116<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 281,116">

25. after: click at 53,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 53,712">

26. after: click at 53,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 53,712">

27. after: click at 85,553<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 85,553">

28. after: click at 52,348<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 52,348">

29. after: click at 52,348<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 52,348">

30. after: click at 195,348<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 195,348">

31. 👁 watched, 1.1 s after click at 160,576<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 160,576">

32. 👁 watched, 2.1 s after click at 160,576<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 160,576">

33. 👁 watched, click at 258,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 258,712">

34. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 258,712">

35. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after click at 258,712">

36. 👁 watched, 3.1 s after click at 258,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.1 s after click at 258,712">

**The screen it ended on**, after: click at 160,576

<img src="final.png" width="512" alt="a log that ended the sleep over half an hour ago says nothing: the final screen">
