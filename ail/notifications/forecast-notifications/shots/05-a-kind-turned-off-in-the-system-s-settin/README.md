# ForecastNotifications · a kind turned off in the system's settings

✅ **Holds.** With Next feed turned off in the system's notification settings and another feed logged afterwards, the shade showed "No notifications", so no "Next feed". Settings › Notifications › What comes next now reads Next feed "Off", Next poop "On", Next sleep and wake-up "On".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a kind turned off in the system's settings
Given the same feeds four, three and two days ago, and a feed logged now, its notification in the shade
When the parent turns off "Next feed" in the system's notification settings, and a few seconds later logs another feed
Then the shade shows no "Next feed" notification
And Settings › Notifications › What comes next reads Next feed "Off", Next poop "On", Next sleep and wake-up "On"
```

**Test data**

- typed “food 4d 08:00; food 4d 11:00; food 3d 0…”
- feeds at 8:00 AM and 11:00 AM four days ago, and at 8:00 AM, 11:00 AM and 2:00 PM three and two days ago
- a feed logged now at New, whose notification read "Next feed in 3h 05m" over "Around 3:55 PM" in the shade
- notifications allowed for the app in the system's settings
- another feed logged at 12:56 with Just the time, after Next feed was turned off

**Steps** (32)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 4d 08:00; food 4d 11:00; food 3d 0…” at 620,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 4d 08:00; food 4d 11:00; food 3d 0…” at 620,489">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.2 s after click at 359,712">

5. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.2 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 258,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 258,712">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 53,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 53,712">

10. after: click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 289,27">

11. after: scroll down at 160,500<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 160,500">

12. after: click at 159,181<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,181">

13. after: click at 281,116<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 281,116">

14. after: click at 53,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 53,712">

15. after: click at 159,181<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,181">

16. after: click at 53,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 53,712">

17. after: click at 160,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 160,712">

18. after: click at 258,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 258,712">

19. after: click at 53,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 53,712">

20. after: click at 102,390<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 102,390">

21. after: click at 258,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 258,712">

22. after: click at 53,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 53,712">

23. after: click at 159,271<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 159,271">

24. after: click at 281,138<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 281,138">

25. after: click at 53,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 53,712">

26. after: click at 26,27<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 26,27">

27. after: wait 1.5 s<br>
   <img src="step-27.png" width="512" alt="step 27: after: wait 1.5 s">

28. after: click at 85,552<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 85,552">

29. after: click at 159,641<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 159,641">

30. after: click at 258,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 258,712">

31. after: click at 53,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 53,712">

32. after: click at 289,27<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 289,27">

**The screen it ended on**, after: scroll down at 160,500

<img src="final.png" width="512" alt="a kind turned off in the system's settings: the final screen">
