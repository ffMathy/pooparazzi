# WokeUpNotification · the woke-up notification

✅ **Holds.** After one tap on Woke up at 12:31 PM, the shade showed "Woke up at 12:31 PM" over "Slept 22m · 12:09 PM – 12:31 PM", matching the sleep's start and length in clock minutes. Expanded, it had the buttons −5m, −10m and −15m (drawn in capitals by the system). Swiping it sideways removed it: the shade now says "No notifications".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the woke-up notification
Given notifications allowed, and a sleep started 20 minutes ago
When the parent taps Woke up on its notification
Then the shade shows "Woke up at" the time now, over "Slept" the sleep's length in clock minutes "·" its start "–" its end ("Slept 21m · 6:07 PM – 6:28 PM")
And it has the buttons "−5m", "−10m" and "−15m", and can be swiped away
```

**Test data**

- typed “sleep 20m to now”
- a running sleep started 20 minutes before setup (12:09 PM), logged on a new US install
- notifications allowed for Pooparazzi in the phone's system settings

**Steps** (47)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,489">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 258,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 258,712">

6. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 258,712">

7. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 258,712">

8. 👁 watched, click at 53,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 53,712">

9. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 53,712">

10. 👁 watched, click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 289,27">

11. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 289,27">

12. 👁 watched, scroll down at 160,500<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, scroll down at 160,500">

13. after: click at 359,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 359,712">

14. 👁 watched, 1.1 s after click at 159,184<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,184">

15. 👁 watched, click at 281,116<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 281,116">

16. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 281,116">

17. 👁 watched, click at 53,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 53,712">

18. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 53,712">

19. 👁 watched, click at 258,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 258,712">

20. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 258,712">

21. 👁 watched, click at 53,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 53,712">

22. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 53,712">

23. 👁 watched, click at 26,27<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 26,27">

24. 👁 watched, 1.1 s after click at 26,27<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 26,27">

25. 👁 watched, click at 258,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 258,712">

26. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 258,712">

27. 👁 watched, click at 160,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 160,712">

28. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 160,712">

29. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 160,712">

30. after: click at 159,184<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 159,184">

31. 👁 watched, 1.1 s after click at 102,390<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 102,390">

32. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 102,390">

33. 👁 watched, 3.1 s after click at 102,390<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.1 s after click at 102,390">

34. after: click at 102,390<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 102,390">

35. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 258,712">

36. 👁 watched, click at 286,114<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 286,114">

37. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 286,114">

38. 👁 watched, click at 77,201<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 77,201">

39. 👁 watched, 1.1 s after click at 77,201<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 77,201">

40. 👁 watched, 2.1 s after click at 77,201<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.1 s after click at 77,201">

41. 👁 watched, click at 286,114<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 286,114">

42. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 286,114">

43. 👁 watched, drag from 60,150 to 300,150<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, drag from 60,150 to 300,150">

44. 👁 watched, 0.6 s after drag from 60,150 to 300,150<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after drag from 60,150 to 300,150">

45. 👁 watched, 1.1 s after drag from 60,150 to 300,150<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after drag from 60,150 to 300,150">

46. 👁 watched, 1.6 s after drag from 60,150 to 300,150<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.6 s after drag from 60,150 to 300,150">

47. 👁 watched, 2.1 s after drag from 60,150 to 300,150<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 2.1 s after drag from 60,150 to 300,150">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="the woke-up notification: the final screen">
