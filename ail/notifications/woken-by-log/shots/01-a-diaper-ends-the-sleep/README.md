# WokenByLog · a diaper ends the sleep

❌ **Does not hold.** The expanded notification reads "Pee just now · 8:46 AM" while the shade's clock says 8:47 AM, and it stayed that way over several looks, more than 10 seconds in all. The spec counts in clock minutes: "just now" only within the change's own minute, "1m ago" once it turns, so it should read "Pee 1m ago · 8:46 AM". The rest matched: collapsed, it showed "Woke up at 8:46 AM" over "The diaper change ended the sleep · Slept 21m"; expanded, it shows the reason, "Slept 21m · 8:25 AM – 8:46 AM", the Today line and the buttons −5m, −10m and −15m.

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
- a new US phone with a sleep started 20 minutes ago (8:25 AM), still running
- notifications allowed for Pooparazzi through the shade's Manage screen
- a pee logged on Home's Diaper sheet at 8:46 AM, which ended the sleep at 21m

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 20m to now” at 630,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m to now” at 630,497">

5. 👁 watched, 3.6 s after click at 358,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.6 s after click at 358,712">

6. 👁 watched, click at 233,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 233,553">

7. after: click at 358,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 358,712">

8. after: click at 87,566<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 87,566">

9. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 233,647">

10. 👁 watched, click at 258,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 258,712">

11. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 258,712">

12. 👁 watched, click at 159,143<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,143">

13. 👁 watched, 1.1 s after click at 159,143<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 159,143">

14. 👁 watched, click at 281,116<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 281,116">

15. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 281,116">

16. 👁 watched, click at 358,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 358,712">

17. 👁 watched, click at 258,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 258,712">

18. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 258,712">

19. 👁 watched, click at 159,143<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 159,143">

20. 👁 watched, 1.1 s after click at 159,143<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 159,143">

21. 👁 watched, click at 281,116<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 281,116">

22. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 281,116">

23. 👁 watched, click at 53,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 53,712">

24. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 53,712">

25. 👁 watched, click at 53,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 53,712">

26. 👁 watched, 1.2 s after click at 53,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.2 s after click at 53,712">

27. 👁 watched, click at 233,553<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 233,553">

28. after: click at 233,647<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 233,647">

29. after: click at 87,566<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 87,566">

30. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 233,647">

31. 👁 watched, click at 258,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 258,712">

32. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 258,712">

33. 👁 watched, click at 286,114<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 286,114">

34. 👁 watched, 1.1 s after click at 286,114<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 286,114">

35. 👁 watched, wait 3 s<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, wait 3 s">

36. 👁 watched, 2.1 s after wait 3 s<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after wait 3 s">

37. 👁 watched, 4.1 s after wait 3 s<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 4.1 s after wait 3 s">

38. 👁 watched, 6.1 s after wait 3 s<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 6.1 s after wait 3 s">

39. 👁 watched, 8.1 s after wait 3 s<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 8.1 s after wait 3 s">

40. 👁 watched, wait 1 s<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, wait 1 s">

41. 👁 watched, wait 1 s<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, wait 1 s">

42. 👁 watched, 10.1 s after wait 1 s<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 10.1 s after wait 1 s">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="a diaper ends the sleep: the final screen">
