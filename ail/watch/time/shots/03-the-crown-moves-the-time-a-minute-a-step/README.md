# WatchTime · the crown moves the time a minute a step

✅ **Holds.** With Time open for a food feed logged at 11:51 PM, three crown steps anticlockwise made it read "Feed · −3m" over 11:48 PM, and one step clockwise then made it read "Feed · −2m" over 11:49 PM, 2 minutes before the clock's 11:51.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged on the watch at 11:51 PM, whose Logged closed before its time was tapped
- a second food feed logged on the watch at 11:51 PM, with Time opened from its Logged
- the simulator's clock set to 0.85 s a step

**Steps** (33)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, click at 227,483<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,483">

5. 👁 watched, 0.5 s after click at 227,483<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.5 s after click at 227,483">

6. 👁 watched, 0.9 s after click at 227,483<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.9 s after click at 227,483">

7. 👁 watched, 1.3 s after click at 227,483<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 227,483">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. 👁 watched, 0.5 s after click at 227,358<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.5 s after click at 227,358">

10. 👁 watched, 0.9 s after click at 227,358<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.9 s after click at 227,358">

11. 👁 watched, click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 840,712">

12. after: click at 227,358<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,358">

13. after: click at 75,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 75,712">

14. 👁 watched, 0.6 s after wait 0.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after wait 0.5 s">

15. 👁 watched, 1.1 s after wait 0.5 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after wait 0.5 s">

16. 👁 watched, wait 0.5 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, wait 0.5 s">

17. after: wait 0.5 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 0.5 s">

18. 👁 watched, 0.6 s after click at 227,358<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 227,358">

19. 👁 watched, 1.1 s after click at 227,358<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 227,358">

20. 👁 watched, click at 227,358<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 227,358">

21. 👁 watched, 0.6 s after click at 227,358<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 227,358">

22. 👁 watched, 1.1 s after click at 227,358<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 227,358">

23. 👁 watched, scroll up at 227,300<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, scroll up at 227,300">

24. 👁 watched, 0.6 s after scroll up at 227,300<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after scroll up at 227,300">

25. 👁 watched, 1.1 s after scroll up at 227,300<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after scroll up at 227,300">

26. 👁 watched, 1.6 s after scroll up at 227,300<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after scroll up at 227,300">

27. 👁 watched, 2.1 s after scroll up at 227,300<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after scroll up at 227,300">

28. after: click at 227,358<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 227,358">

29. 👁 watched, 0.6 s after scroll down at 227,300<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after scroll down at 227,300">

30. 👁 watched, 1.1 s after scroll down at 227,300<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after scroll down at 227,300">

31. 👁 watched, 1.6 s after scroll down at 227,300<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.6 s after scroll down at 227,300">

32. 👁 watched, 2.1 s after scroll down at 227,300<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after scroll down at 227,300">

33. 👁 watched, 2.6 s after scroll down at 227,300<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.6 s after scroll down at 227,300">

**The screen it ended on**, after: scroll down at 227,300

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
