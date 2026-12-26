# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Food at 8:31 PM" (10 minutes before the feed was logged at 8:41 PM) and "Woke up too" was gone. Once Logged closed, Main's title reads "Asleep 6m" at 8:42, which is how long since the sleep's start at 8:36 PM (the minute turned from 8:41 while Logged closed), and the sleep edge button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed moved to before the sleep began leaves it running
Given a sleep that started 5 minutes ago, and Logged for a food feed logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done
Then Logged reads "Food at" the time 10 minutes ago, and "Woke up too" is gone
And once Logged has closed, Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), and the sleep edge button "Woke up"
```

**Test data**

- a fresh watch (New watch)
- a sleep with its start moved to 8:36 PM, 5 minutes before the feed was logged
- a food feed logged at 8:41 PM, reading "Woke up too", then moved to 8:31 PM

**Steps** (43)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 227,480<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,480">

4. after: click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,382">

5. after: click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 155,324">

6. after: wait 0.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.5 s">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: click at 841,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 841,712">

9. after: click at 841,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 841,712">

10. after: click at 228,191<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 228,191">

11. after: scroll down at 227,400<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 227,400">

12. after: click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,508">

13. after: wait 15 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 15 s">

14. 👁 watched, 0.5 s after click at 227,270<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.5 s after click at 227,270">

15. 👁 watched, 0.9 s after click at 227,270<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.9 s after click at 227,270">

16. 👁 watched, click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 227,484">

17. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.5 s after click at 227,484">

18. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.9 s after click at 227,484">

19. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.3 s after click at 227,484">

20. after: click at 227,270<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,270">

21. after: click at 841,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 841,712">

22. after: click at 572,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 572,712">

23. after: click at 227,490<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,490">

24. after: wait 5 s<br>
   <img src="step-24.png" width="512" alt="step 24: after: wait 5 s">

25. after: click at 228,191<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 228,191">

26. after: click at 155,324<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 155,324">

27. after: scroll down at 227,400<br>
   <img src="step-27.png" width="512" alt="step 27: after: scroll down at 227,400">

28. after: click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 227,508">

29. after: click at 841,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 841,712">

30. after: click at 227,270<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 227,270">

31. after: click at 227,484<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 227,484">

32. after: click at 227,360<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 227,360">

33. after: wait 0.3 s<br>
   <img src="step-33.png" width="512" alt="step 33: after: wait 0.3 s">

34. after: wait 0.3 s<br>
   <img src="step-34.png" width="512" alt="step 34: after: wait 0.3 s">

35. after: wait 0.3 s<br>
   <img src="step-35.png" width="512" alt="step 35: after: wait 0.3 s">

36. after: wait 0.3 s<br>
   <img src="step-36.png" width="512" alt="step 36: after: wait 0.3 s">

37. after: click at 841,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 841,712">

38. 👁 watched, 0.6 s after click at 841,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 841,712">

39. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 841,712">

40. 👁 watched, 1.6 s after click at 841,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.6 s after click at 841,712">

41. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.1 s after click at 841,712">

42. 👁 watched, 2.6 s after click at 841,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2.6 s after click at 841,712">

43. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 3.1 s after click at 841,712">

**The screen it ended on**, after: click at 841,712

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
