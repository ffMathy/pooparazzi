# TopBar · the top bar opens History, Statistics and Settings

✅ **Holds.** On a new install ("Baby", "No feeds yet"), tapping History opened the screen titled "History", tapping Statistics opened "Statistics" and tapping Settings opened "Settings". Back returned to Home each time; the screen now shows Home with "Baby", the three top bar buttons, Last fed, Today, Feed, Diaper and Start sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the top bar opens History, Statistics and Settings
Given a new install
When the parent taps History, goes back, taps Statistics, goes back and taps Settings
Then each opens its screen ("History", "Statistics", "Settings"), and back returns to Home
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 204,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 204,27">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. 👁 watched, 0.6 s after click at 26,27<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 26,27">

5. 👁 watched, 1.1 s after click at 26,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 26,27">

6. 👁 watched, 1.7 s after click at 26,27<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.7 s after click at 26,27">

7. 👁 watched, click at 247,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 247,27">

8. 👁 watched, 0.6 s after click at 247,27<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 247,27">

9. 👁 watched, 1.1 s after click at 247,27<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 247,27">

10. 👁 watched, 1.6 s after click at 247,27<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 247,27">

11. 👁 watched, click at 26,27<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 26,27">

12. 👁 watched, 0.6 s after click at 26,27<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 26,27">

13. 👁 watched, 1.1 s after click at 26,27<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 26,27">

14. 👁 watched, 1.7 s after click at 26,27<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.7 s after click at 26,27">

15. 👁 watched, click at 289,27<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 289,27">

16. 👁 watched, 0.6 s after click at 289,27<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 289,27">

17. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 289,27">

18. 👁 watched, 1.6 s after click at 289,27<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 289,27">

19. 👁 watched, click at 26,27<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 26,27">

20. 👁 watched, 0.6 s after click at 26,27<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 26,27">

21. 👁 watched, 1.1 s after click at 26,27<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 26,27">

22. 👁 watched, 1.7 s after click at 26,27<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.7 s after click at 26,27">

23. 👁 watched, 2.1 s after click at 26,27<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 26,27">

**The screen it ended on**, after: click at 26,27

<img src="final.png" width="512" alt="the top bar opens History, Statistics and Settings: the final screen">
