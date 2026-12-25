# WatchTime · the crown on main moves a running sleep's start

✅ **Holds.** With a sleep running since 3:19 PM (Main read "Asleep 30m" at 3:49), turning the crown one step on Main opened Time, which reads "Asleep" over "3:19 PM", the sleep's start, with −5m, +5m and Done.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown on main moves a running sleep's start
Given a sleep that started 30 minutes ago
When the parent turns the crown on Main
Then Time reads "Asleep" over the sleep's start
```

**Test data**

- a running sleep whose start was moved to 3:19 PM, 30 minutes before the watch clock's 3:49

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after scroll down at 227,400">

7. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after scroll down at 227,400">

8. 👁 watched, 1.6 s after scroll down at 227,400<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after scroll down at 227,400">

9. 👁 watched, 2.1 s after scroll down at 227,400<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after scroll down at 227,400">

10. 👁 watched, 2.6 s after scroll down at 227,400<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.6 s after scroll down at 227,400">

**The screen it ended on**, after: scroll down at 227,400

<img src="final.png" width="512" alt="the crown on main moves a running sleep's start: the final screen">
