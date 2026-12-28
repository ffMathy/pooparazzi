# ForecastNotifications · a kind turned off in the system's settings

✅ **Holds.** With the Given's feeds logged, the shade showed "Next feed in 3h 00m" over "Around 1:40 AM". After "Next feed" was turned off on its system notification page and another feed was logged with Just the time, the shade showed "No notifications", so no "Next feed" notification. Settings › Notifications › What comes next now reads Next feed "Off", Next poop "On", Next sleep and wake-up "On".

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

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds at 8:00 AM and 11:00 AM four days ago, and at 8:00 AM, 11:00 AM and 2:00 PM three and two days ago
- a feed logged now (10:37 PM) on a new US install
- notifications allowed for the app in the system's settings
- "Next feed" turned off in the system's notification settings
- another feed logged with Just the time at 10:40 PM, after "Next feed" was turned off

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,444">

3. after: click at 957,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,453">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,452<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,452">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

6. after: click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 258,712">

7. after: click at 53,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 53,712">

8. after: click at 289,27<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 289,27">

9. after: scroll down at 160,500<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 160,500">

10. after: click at 159,199<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,199">

11. after: click at 281,116<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 281,116">

12. after: click at 258,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 258,712">

13. after: click at 53,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 53,712">

14. after: click at 53,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 53,712">

15. after: click at 27,27<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 27,27">

16. after: click at 258,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 258,712">

17. after: click at 53,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 53,712">

18. after: click at 289,27<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 289,27">

19. after: scroll down at 160,500<br>
   <img src="step-19.png" width="512" alt="step 19: after: scroll down at 160,500">

20. after: click at 159,291<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 159,291">

21. after: click at 281,139<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 281,139">

22. after: click at 53,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 53,712">

23. after: click at 27,27<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 27,27">

24. after: click at 85,552<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 85,552">

25. after: click at 159,641<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 159,641">

26. after: click at 258,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 258,712">

27. after: click at 53,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 53,712">

28. after: click at 289,27<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 289,27">

**The screen it ended on**, after: scroll down at 160,500

<img src="final.png" width="512" alt="a kind turned off in the system's settings: the final screen">
