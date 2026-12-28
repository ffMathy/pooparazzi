# WatchTime · the crown moves the time a minute a step

✅ **Holds.** With Time open for a food feed logged at 7:14 PM, three crown steps anticlockwise made it read "Feed · −3m" over 7:11 PM. One step clockwise then made it read "Feed · −2m" over 7:12 PM, 2 minutes before the 7:14 on the watch's clock.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- a food feed logged on the watch at 7:14 PM, with its Time screen opened from Logged

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 950,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 950,712">

3. after: click at 950,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 950,712">

4. after: click at 227,358<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,358">

5. 👁 watched, 0.6 s after scroll up at 227,400<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after scroll up at 227,400">

6. 👁 watched, 1.1 s after scroll up at 227,400<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after scroll up at 227,400">

7. 👁 watched, 1.6 s after scroll up at 227,400<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after scroll up at 227,400">

8. after: scroll up at 227,400<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll up at 227,400">

9. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after scroll down at 227,400">

10. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after scroll down at 227,400">

11. 👁 watched, 1.6 s after scroll down at 227,400<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after scroll down at 227,400">

**The screen it ended on**, after: scroll down at 227,400

<img src="final.png" width="512" alt="the crown moves the time a minute a step: the final screen">
