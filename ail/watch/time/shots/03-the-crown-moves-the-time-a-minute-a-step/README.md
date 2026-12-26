# WatchTime · the crown moves the time a minute a step

✅ **Holds.** After three crown steps anticlockwise Time read "Feed · −3m" over 7:03 PM; after one step clockwise it reads "Feed · −2m" over 7:04 PM, 2 minutes before the 7:06 PM at which the feed was logged and Time opened (the watch's clock has since turned to 7:07).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged on the watch at 7:06 PM, its Time opened from Logged and moved to 7:04 PM without tapping Done
- earlier food feeds logged on the watch while setting up, whose Logged closed before Time could be opened
- the app's clock control set to "Clock: 0.85 s a step" so that Logged stayed open long enough to tap its time

**Steps** (27)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.5 s after click at 227,484">

4. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.9 s after click at 227,484">

5. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.3 s after click at 227,484">

6. after: click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,484">

7. 👁 watched, 0.6 s after click at 250,382<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 250,382">

8. 👁 watched, click at 75,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 75,712">

9. after: click at 250,382<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 250,382">

10. after: click at 227,271<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,271">

11. 👁 watched, 0.7 s after click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.7 s after click at 227,484">

12. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.3 s after click at 227,484">

13. after: click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,484">

14. 👁 watched, 0.5 s after click at 250,382<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.5 s after click at 250,382">

15. 👁 watched, click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 840,712">

16. after: click at 250,382<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 250,382">

17. after: click at 75,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 75,712">

18. after: wait 0.5 s<br>
   <img src="step-18.png" width="512" alt="step 18: after: wait 0.5 s">

19. after: wait 0.3 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 0.3 s">

20. after: click at 250,382<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 250,382">

21. 👁 watched, 0.5 s after scroll up at 227,400<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.5 s after scroll up at 227,400">

22. 👁 watched, 0.9 s after scroll up at 227,400<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.9 s after scroll up at 227,400">

23. 👁 watched, wait 0.5 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, wait 0.5 s">

24. after: scroll up at 227,400<br>
   <img src="step-24.png" width="512" alt="step 24: after: scroll up at 227,400">

25. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after scroll down at 227,400">

26. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after scroll down at 227,400">

27. 👁 watched, 1.6 s after scroll down at 227,400<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.6 s after scroll down at 227,400">

**The screen it ended on**, after: scroll down at 227,400

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
