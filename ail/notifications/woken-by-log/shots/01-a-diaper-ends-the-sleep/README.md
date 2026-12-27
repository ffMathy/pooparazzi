# WokenByLog · a diaper ends the sleep

✅ **Holds.** With notifications allowed, logging a pee at 10:23 PM ended the sleep running since 10:02 PM. The collapsed notification read "Woke up at 10:23 PM" over "The diaper change ended the sleep · Slept 21m". Expanded it reads "The diaper change ended the sleep", "Slept 21m · 10:02 PM – 10:23 PM", "Pee 1m ago · 10:23 PM" (the clock is at 10:24 PM), then "Today · 0 feeds · 1 pee · 0 poop · 21m sleep", with the buttons −5m, −10m and −15m. The length is 21m because a minute of real time passed during setup.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper ends the sleep
Given notifications allowed, and a sleep started 20 minutes ago
When the parent logs a pee on Home's Diaper sheet now
Then the shade shows "Woke up at" the time now, over "The diaper change ended the sleep · Slept" the sleep's length ("Slept 20m")
And expanded it reads "The diaper change ended the sleep", then "Slept" its length "·" its start "–" its end, then "Pee" how long since the change in clock minutes ("just now" within its minute, "1m ago" once it turns) "·" the time, then the Today line
And it has the buttons "−5m", "−10m" and "−15m"
```

**Test data**

- typed “sleep 20m to now”
- a fresh US install with notifications switched on in the app's notification settings
- a sleep started 20 minutes before the install, at 10:02 PM, still running
- a pee logged on Home's Diaper sheet at 10:23 PM

**Steps** (50)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,451">

3. 👁 watched, 2.2 s after click at 356,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.2 s after click at 356,712">

4. 👁 watched, 4.2 s after click at 356,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.2 s after click at 356,712">

5. 👁 watched, 6.2 s after click at 356,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.2 s after click at 356,712">

6. 👁 watched, 8.2 s after click at 356,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.2 s after click at 356,712">

7. 👁 watched, click at 233,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 233,553">

8. after: click at 356,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 356,712">

9. after: click at 87,566<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 87,566">

10. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 233,647">

11. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 233,647">

12. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 233,647">

13. 👁 watched, click at 258,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 258,712">

14. 👁 watched, 0.6 s after click at 258,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 258,712">

15. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 258,712">

16. 👁 watched, 1.6 s after click at 258,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 258,712">

17. 👁 watched, click at 159,143<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 159,143">

18. 👁 watched, 0.6 s after click at 159,143<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 159,143">

19. 👁 watched, 1.1 s after click at 159,143<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 159,143">

20. 👁 watched, 1.6 s after click at 159,143<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 159,143">

21. 👁 watched, click at 281,116<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 281,116">

22. after: click at 233,647<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 233,647">

23. 👁 watched, 3.2 s after click at 356,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.2 s after click at 356,712">

24. 👁 watched, 6.2 s after click at 356,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 6.2 s after click at 356,712">

25. 👁 watched, click at 258,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 258,712">

26. after: click at 356,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 356,712">

27. 👁 watched, 0.6 s after click at 159,143<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 159,143">

28. 👁 watched, 1.1 s after click at 159,143<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 159,143">

29. 👁 watched, 1.6 s after click at 159,143<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 159,143">

30. 👁 watched, click at 281,116<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 281,116">

31. after: click at 159,143<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 159,143">

32. 👁 watched, 0.6 s after click at 52,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 52,712">

33. 👁 watched, 1.1 s after click at 52,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 52,712">

34. 👁 watched, click at 52,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 52,712">

35. 👁 watched, 0.7 s after click at 52,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.7 s after click at 52,712">

36. 👁 watched, 1.2 s after click at 52,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.2 s after click at 52,712">

37. 👁 watched, click at 233,553<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 233,553">

38. after: click at 52,712<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 52,712">

39. after: click at 87,566<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 87,566">

40. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 233,647">

41. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 233,647">

42. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.6 s after click at 233,647">

43. 👁 watched, click at 258,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 258,712">

44. 👁 watched, 0.6 s after click at 258,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 258,712">

45. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 258,712">

46. 👁 watched, 1.6 s after click at 258,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.6 s after click at 258,712">

47. 👁 watched, click at 286,114<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 286,114">

48. 👁 watched, 0.6 s after click at 286,114<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.6 s after click at 286,114">

49. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.1 s after click at 286,114">

50. 👁 watched, 1.6 s after click at 286,114<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.6 s after click at 286,114">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="a diaper ends the sleep: the final screen">
