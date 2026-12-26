# WatchTime · the crown on main moves a running sleep's start

✅ **Holds.** With Main reading "Asleep 30m" (asleep since 6:54 PM, clock 7:24), one turn of the crown on Main opened Time, which reads "Asleep" over "6:54 PM", the sleep's start, with −5m, +5m and Done below.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown on main moves a running sleep's start
Given a sleep that started 30 minutes ago
When the parent turns the crown on Main
Then Time reads "Asleep" over the sleep's start
```

**Test data**

- a running sleep on the watch, its start moved to 6:54 PM through Time so that it started 30 minutes before the watch's clock (7:24)

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. 👁 watched, 0.6 s after scroll up at 227,345<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after scroll up at 227,345">

6. 👁 watched, 1.1 s after scroll up at 227,345<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after scroll up at 227,345">

7. 👁 watched, 1.6 s after scroll up at 227,345<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after scroll up at 227,345">

8. 👁 watched, 2.1 s after scroll up at 227,345<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after scroll up at 227,345">

9. 👁 watched, 2.6 s after scroll up at 227,345<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after scroll up at 227,345">

10. 👁 watched, 3.1 s after scroll up at 227,345<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after scroll up at 227,345">

**The screen it ended on**, after: scroll up at 227,345

<img src="final.png" width="512" alt="the crown on main moves a running sleep's start: the final screen">
