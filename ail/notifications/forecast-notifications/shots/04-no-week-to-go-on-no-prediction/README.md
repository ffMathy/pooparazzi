# ForecastNotifications · no week to go on, no prediction

✅ **Holds.** On a new install with notifications allowed and a single feed logged now, the open shade reads "No notifications" and lists none, even after a minute passed with the app closed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: no week to go on, no prediction
Given notifications allowed, and a feed logged now on a new install
Then the shade shows no notification
```

**Test data**

- typed “feed now”
- a new US install with one feed logged now (Sun 27 Dec 22:36), Just the time
- notifications allowed for the app in the system's notification settings

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed now” at 620,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed now” at 620,451">

3. after: click at 957,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,453">

4. after: type “feed now” at 620,451<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed now” at 620,451">

5. 👁 watched, 3.2 s after click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 357,712">

6. 👁 watched, 6.2 s after click at 357,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 357,712">

7. 👁 watched, click at 289,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 289,27">

8. after: click at 357,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 357,712">

9. after: scroll down at 160,500<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 160,500">

10. after: click at 159,189<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,189">

11. after: click at 281,116<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 281,116">

12. after: click at 53,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 53,712">

13. after: click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,712">

14. after: let 1 min pass<br>
   <img src="step-14.png" width="512" alt="step 14: after: let 1 min pass">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="no week to go on, no prediction: the final screen">
