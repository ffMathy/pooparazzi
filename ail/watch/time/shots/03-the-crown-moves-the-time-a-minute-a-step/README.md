# WatchTime · the crown moves the time a minute a step

✅ **Holds.** With the clock at 4:12 and Time open on a feed logged at 4:12 AM, three crown steps anticlockwise made Time read "Feed · −3m" over 4:09 AM. One step clockwise then made it read "Feed · −2m" over 4:10 AM, which is 2 minutes ago.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged on the watch at 4:11 AM, whose Logged closed before its time was tapped
- a food feed logged on the watch at 4:12 AM, with Time opened from its Logged
- the demo clock set to "0.85 s a step" so that Logged stayed open

**Steps** (34)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 227,271">

5. 👁 watched, 2.1 s after click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 227,271">

6. after: click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,271">

7. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.5 s after click at 227,484">

8. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.9 s after click at 227,484">

9. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.3 s after click at 227,484">

10. after: click at 227,484<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,484">

11. 👁 watched, 0.5 s after click at 248,382<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.5 s after click at 248,382">

12. 👁 watched, 0.9 s after click at 248,382<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.9 s after click at 248,382">

13. 👁 watched, click at 75,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 75,712">

14. after: click at 248,382<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 248,382">

15. after: click at 841,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 841,712">

16. after: click at 227,271<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,271">

17. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 227,484">

18. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 227,484">

19. 👁 watched, click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 950,712">

20. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 950,712">

21. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 950,712">

22. 👁 watched, click at 248,382<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 248,382">

23. 👁 watched, 0.6 s after click at 248,382<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 248,382">

24. 👁 watched, 1.1 s after click at 248,382<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 248,382">

25. 👁 watched, scroll up at 227,400<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, scroll up at 227,400">

26. 👁 watched, 0.6 s after scroll up at 227,400<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after scroll up at 227,400">

27. 👁 watched, 1.1 s after scroll up at 227,400<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after scroll up at 227,400">

28. 👁 watched, click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 950,712">

29. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 950,712">

30. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 950,712">

31. 👁 watched, scroll down at 227,400<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, scroll down at 227,400">

32. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after scroll down at 227,400">

33. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after scroll down at 227,400">

34. 👁 watched, 1.6 s after scroll down at 227,400<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after scroll down at 227,400">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
