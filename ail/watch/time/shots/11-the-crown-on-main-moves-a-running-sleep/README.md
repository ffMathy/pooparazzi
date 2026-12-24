# WatchTime · the crown on main moves a running sleep's start

✅ **Holds.** After one turn of the crown on Main, with a sleep running since 7:17 AM (30 minutes before the clock's 7:47), Time opened reading "Asleep" over "7:17 AM", the sleep's start, with −5m, +5m and Done below; the screen reader reads "Asleep, 7:17 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown on main moves a running sleep's start
Given a sleep that started 30 minutes ago
When the parent turns the crown on Main
Then Time reads "Asleep" over the sleep's start
```

**Test data**

- a running sleep whose start was moved to 7:17 AM, 30 minutes before the clock's 7:47, through Time on the watch

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 244,191<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 244,191">

3. after: click at 299,324<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 299,324">

4. after: scroll down at 227,400<br>
   <img src="step-04.png" width="512" alt="step 4: after: scroll down at 227,400">

5. after: click at 227,508<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,508">

6. 👁 watched, 0.6 s after scroll up at 227,400<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after scroll up at 227,400">

7. 👁 watched, 1.1 s after scroll up at 227,400<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after scroll up at 227,400">

8. 👁 watched, 1.6 s after scroll up at 227,400<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after scroll up at 227,400">

**The screen it ended on**, after: scroll up at 227,400

<img src="final.png" width="512" alt="the crown on main moves a running sleep's start: the final screen">
