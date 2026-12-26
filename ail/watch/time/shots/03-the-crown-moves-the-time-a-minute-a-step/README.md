# WatchTime · the crown moves the time a minute a step

✅ **Holds.** Time opened as "Feed" over 11:31 AM. After three crown steps anticlockwise it read "Feed · −3m" over 11:28 AM, and after one step clockwise it reads "Feed · −2m" over 11:29 AM, spoken "Feed, 11:29 AM, 2 minutes earlier". That is 2 minutes before the feed's logged time of 11:31; the watch's clock only turned to 11:32 while the steps were being made.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged on the watch at 11:31 AM, its Time opened from Logged and moved to −2m (not confirmed with Done)
- an earlier food feed logged on the watch, whose Logged closed before its time could be tapped
- the clock switch set to 0.85 s a step, to have time to tap Logged's time

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,271">

4. 👁 watched, click at 200,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 200,484">

5. 👁 watched, 0.6 s after click at 200,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 200,484">

6. 👁 watched, 1.1 s after click at 200,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 200,484">

7. 👁 watched, 1.6 s after click at 200,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 200,484">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. after: wait 0.3 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.3 s">

11. after: wait 0.3 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 0.3 s">

12. after: click at 227,382<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,382">

13. 👁 watched, 0.6 s after scroll up at 227,400<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after scroll up at 227,400">

14. 👁 watched, 1.1 s after scroll up at 227,400<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after scroll up at 227,400">

15. 👁 watched, 1.6 s after scroll up at 227,400<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after scroll up at 227,400">

16. 👁 watched, 2.1 s after scroll up at 227,400<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after scroll up at 227,400">

17. after: scroll up at 227,400<br>
   <img src="step-17.png" width="512" alt="step 17: after: scroll up at 227,400">

18. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after scroll down at 227,400">

19. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after scroll down at 227,400">

20. 👁 watched, 1.6 s after scroll down at 227,400<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after scroll down at 227,400">

21. 👁 watched, 2.1 s after scroll down at 227,400<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after scroll down at 227,400">

22. 👁 watched, 2.6 s after scroll down at 227,400<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.6 s after scroll down at 227,400">

23. 👁 watched, 3.1 s after scroll down at 227,400<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.1 s after scroll down at 227,400">

**The screen it ended on**, after: scroll down at 227,400

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
