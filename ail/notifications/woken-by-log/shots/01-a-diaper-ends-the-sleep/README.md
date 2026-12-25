# WokenByLog · a diaper ends the sleep

✅ **Holds.** After a pee was logged at 12:40 PM during a sleep running since 12:19 PM, the collapsed notification in the shade read "Woke up at 12:40 PM" over "The diaper change ended the sleep · Slept 21m", which is the sleep's actual length. Expanded, it reads "The diaper change ended the sleep", "Slept 21m · 12:19 PM – 12:40 PM", "Pee 1m ago · 12:40 PM" (the shade's clock says 12:41 PM), then "Today · 0 feeds · 1 pee · 0 poop · 21m sleep". The buttons −5m, −10m and −15m are there (drawn in capitals as −5M, −10M, −15M; the screen reader reads −5m, −10m, −15m).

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
- a running sleep started 20 minutes before now (12:19 PM), logged with "sleep 20m to now" on a new US phone
- notifications allowed in the phone's settings
- a pee logged now (12:40 PM) on Home's Diaper sheet, which ended the sleep

**Steps** (43)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,489">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, wait 1.5 s">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: click at 87,566<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 87,566">

8. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 233,647">

9. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 233,647">

10. 👁 watched, click at 258,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 258,712">

11. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 258,712">

12. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 258,712">

13. 👁 watched, click at 53,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 53,712">

14. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 53,712">

15. 👁 watched, click at 289,27<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 289,27">

16. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 289,27">

17. 👁 watched, scroll down at 160,500<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, scroll down at 160,500">

18. after: click at 233,647<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 233,647">

19. 👁 watched, 1.1 s after click at 159,191<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 159,191">

20. 👁 watched, click at 281,116<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 281,116">

21. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 281,116">

22. 👁 watched, click at 359,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 359,712">

23. 👁 watched, click at 289,27<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 289,27">

24. 👁 watched, 0.8 s after click at 289,27<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.8 s after click at 289,27">

25. 👁 watched, scroll down at 160,500<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, scroll down at 160,500">

26. after: click at 159,191<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 159,191">

27. 👁 watched, 1.1 s after click at 159,191<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 159,191">

28. 👁 watched, click at 281,116<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 281,116">

29. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 281,116">

30. 👁 watched, click at 53,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 53,712">

31. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 53,712">

32. 👁 watched, click at 26,27<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 26,27">

33. 👁 watched, 1.1 s after click at 26,27<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 26,27">

34. 👁 watched, click at 233,553<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 233,553">

35. 👁 watched, 1.1 s after click at 233,553<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 233,553">

36. 👁 watched, click at 87,566<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 87,566">

37. after: click at 159,191<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 159,191">

38. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 233,647">

39. 👁 watched, click at 258,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 258,712">

40. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 258,712">

41. 👁 watched, click at 286,114<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 286,114">

42. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 286,114">

43. 👁 watched, 2.1 s after click at 286,114<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.1 s after click at 286,114">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="a diaper ends the sleep: the final screen">
