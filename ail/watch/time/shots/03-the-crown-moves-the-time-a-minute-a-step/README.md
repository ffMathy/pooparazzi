# WatchTime · the crown moves the time a minute a step

✅ **Holds.** With Time open on a food feed logged at 12:53 AM, three crown steps anticlockwise made it read "Feed · −3m" over 12:50 AM. One step clockwise then made it read "Feed · −2m" over 12:51 AM, 2 minutes before the watch's clock of 12:53.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged on the watch at 12:53 AM, with Time opened from its Logged screen
- an earlier food feed logged on the watch during setup, whose Logged screen closed before its time could be tapped

**Steps** (29)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 227,271">

5. after: click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,271">

6. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 227,484">

7. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 227,484">

8. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 227,484">

9. after: click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,484">

10. after: click at 841,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 841,712">

11. after: wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1 s">

12. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 227,484">

13. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,484">

14. 👁 watched, click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 950,712">

15. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 950,712">

16. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 950,712">

17. after: click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,484">

18. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 950,712">

19. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 950,712">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. 👁 watched, 0.6 s after scroll up at 227,400<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after scroll up at 227,400">

22. 👁 watched, 1.1 s after scroll up at 227,400<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after scroll up at 227,400">

23. 👁 watched, click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 950,712">

24. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 950,712">

25. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 950,712">

26. 👁 watched, scroll down at 227,400<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, scroll down at 227,400">

27. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after scroll down at 227,400">

28. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after scroll down at 227,400">

29. 👁 watched, 1.6 s after scroll down at 227,400<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after scroll down at 227,400">

**The screen it ended on**, after: scroll up at 227,400

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
