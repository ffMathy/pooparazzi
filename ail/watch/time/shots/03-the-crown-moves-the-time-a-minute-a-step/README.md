# WatchTime · the crown moves the time a minute a step

✅ **Holds.** With the clock at 8:28, turning the crown three steps anticlockwise made Time read "Feed · −3m" over 8:25 PM. One step clockwise then made it read "Feed · −2m" over 8:26 PM, which is 2 minutes ago.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged on the watch at 8:28 PM on the first try, whose Logged closed before its time could be tapped
- a second food feed logged on the watch at 8:28 PM, with Time opened from its Logged
- the test clock switched to 0.85 s a step so that Logged stayed open long enough

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,484">

4. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,484">

5. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,484">

6. after: click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,484">

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. after: wait 0.7 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.7 s">

9. after: wait 0.3 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.3 s">

10. after: click at 227,382<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,382">

11. 👁 watched, 0.6 s after scroll up at 227,345<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after scroll up at 227,345">

12. 👁 watched, 1.1 s after scroll up at 227,345<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after scroll up at 227,345">

13. 👁 watched, 1.6 s after scroll up at 227,345<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after scroll up at 227,345">

14. 👁 watched, 2.1 s after scroll up at 227,345<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after scroll up at 227,345">

15. after: scroll up at 227,345<br>
   <img src="step-15.png" width="512" alt="step 15: after: scroll up at 227,345">

16. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after scroll down at 227,345">

17. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after scroll down at 227,345">

18. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after scroll down at 227,345">

19. 👁 watched, 2.1 s after scroll down at 227,345<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after scroll down at 227,345">

20. 👁 watched, 2.6 s after scroll down at 227,345<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.6 s after scroll down at 227,345">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
