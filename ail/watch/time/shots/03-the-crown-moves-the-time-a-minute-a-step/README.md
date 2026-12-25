# WatchTime · the crown moves the time a minute a step

✅ **Holds.** With the clock at 9:16 and Time open for a food feed logged just now, three crown steps anticlockwise made Time read "Feed · −3m" over 9:13 AM. One step clockwise then made it read "Feed · −2m" over 9:14 AM, which is 2 minutes ago.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged at 9:16 AM, left unmoved while getting the timing right
- a second food feed logged at 9:16 AM, whose Time was opened from Logged and moved with the crown (Done not tapped)
- the simulator's clock slowed to 0.85 s a step so Logged stayed open

**Steps** (22)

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

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,484">

10. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,484">

11. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,484">

12. 👁 watched, click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 950,712">

13. after: click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,484">

14. after: click at 227,382<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,382">

15. 👁 watched, 0.6 s after scroll up at 227,400<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after scroll up at 227,400">

16. 👁 watched, 1.1 s after scroll up at 227,400<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after scroll up at 227,400">

17. 👁 watched, 1.6 s after scroll up at 227,400<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after scroll up at 227,400">

18. after: scroll up at 227,400<br>
   <img src="step-18.png" width="512" alt="step 18: after: scroll up at 227,400">

19. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after scroll down at 227,400">

20. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after scroll down at 227,400">

21. 👁 watched, 1.6 s after scroll down at 227,400<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after scroll down at 227,400">

22. 👁 watched, 2.1 s after scroll down at 227,400<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after scroll down at 227,400">

**The screen it ended on**, after: scroll down at 227,400

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
