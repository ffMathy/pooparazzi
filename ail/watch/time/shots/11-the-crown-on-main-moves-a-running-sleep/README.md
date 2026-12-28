# WatchTime · the crown on main moves a running sleep's start

✅ **Holds.** After turning the crown on Main, Time opened reading "Asleep" over "6:58 PM", the start of the sleep that began 30 minutes before the clock's 7:28, with −5m, +5m and Done below.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown on main moves a running sleep's start
Given a sleep that started 30 minutes ago
When the parent turns the crown on Main
Then Time reads "Asleep" over the sleep's start
```

**Test data**

- typed “sleep 30m to now”
- a running sleep started 30 minutes ago, at 6:58 PM (logged with "sleep 30m to now")

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: type “sleep 30m to now” at 620,444<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “sleep 30m to now” at 620,444">

4. after: click at 957,453<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 957,453">

5. after: type “sleep 30m to now” at 620,451<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 30m to now” at 620,451">

6. after: click at 357,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 357,712">

7. after: click at 951,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 951,712">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="the crown on main moves a running sleep's start: the final screen">
