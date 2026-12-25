# WokeUpNotification · an Earlier offset moves the wake-up

✅ **Holds.** After one tap on −10m the notification went from "Woke up at 12:33 PM", "Slept 22m · 12:11 PM – 12:33 PM" to "Woke up at 12:23 PM", "Slept 12m · 12:11 PM – 12:23 PM": 10 minutes before the Woke up tap (12:33 PM), and 10 minutes less sleep. Its buttons read "−5m", "✓ −10m" and "−15m" (drawn in capitals by the system, as the look says).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an Earlier offset moves the wake-up
Given the woke-up notification of a sleep that started 20 minutes ago
When the parent taps −10m on it
Then it reads "Woke up at" 10 minutes before the tap, and "Slept" 10 minutes less
And its buttons read "−5m", "✓ −10m" and "−15m"
```

**Test data**

- a running sleep started 20 minutes before now (12:11 PM), logged on a new US phone
- notifications allowed for Pooparazzi in the system settings
- the sleep ended at 12:33 PM with Woke up on its notification

**Steps** (43)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 258,712">

7. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 258,712">

8. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 258,712">

9. 👁 watched, click at 53,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 53,712">

10. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 53,712">

11. 👁 watched, click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 289,27">

12. after: click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 359,712">

13. after: scroll down at 160,500<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll down at 160,500">

14. 👁 watched, 1.1 s after click at 158,182<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 158,182">

15. 👁 watched, 2.1 s after click at 158,182<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 158,182">

16. 👁 watched, click at 281,116<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 281,116">

17. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 281,116">

18. 👁 watched, click at 53,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 53,712">

19. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 53,712">

20. 👁 watched, click at 258,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 258,712">

21. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 258,712">

22. 👁 watched, click at 53,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 53,712">

23. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 53,712">

24. 👁 watched, click at 26,27<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 26,27">

25. 👁 watched, 1.1 s after click at 26,27<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 26,27">

26. 👁 watched, click at 258,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 258,712">

27. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 258,712">

28. 👁 watched, click at 160,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 160,712">

29. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 160,712">

30. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 160,712">

31. after: click at 158,182<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 158,182">

32. 👁 watched, 1.1 s after click at 102,396<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 102,396">

33. 👁 watched, click at 258,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 258,712">

34. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 258,712">

35. 👁 watched, click at 286,114<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 286,114">

36. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 286,114">

37. 👁 watched, click at 77,201<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 77,201">

38. 👁 watched, 1.1 s after click at 77,201<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 77,201">

39. 👁 watched, click at 286,114<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 286,114">

40. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 286,114">

41. 👁 watched, click at 113,201<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 113,201">

42. 👁 watched, 1.1 s after click at 113,201<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 113,201">

43. 👁 watched, 2.1 s after click at 113,201<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.1 s after click at 113,201">

**The screen it ended on**, after: click at 102,396

<img src="final.png" width="512" alt="an Earlier offset moves the wake-up: the final screen">
