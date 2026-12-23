# WatchTime · the crown on main moves a running sleep's start

✅ **Holds.** After turning the crown one notch on Main, Time opened reading "Asleep" (no offset) over "10:11 PM", the running sleep's start, with −5m, +5m and Done. The clock read 10:42, so the start was about 30 minutes ago (31 clock minutes, as the minute turned during setup).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown on main moves a running sleep's start
Given a sleep that started 30 minutes ago
When the parent turns the crown on Main
Then Time reads "Asleep" over the sleep's start
```

**Test data**

- a running sleep whose start was moved to 10:11 PM, about 30 minutes before the crown was turned

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,191<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,191">

3. after: click at 299,324<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 299,324">

4. after: click at 227,508<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,508">

5. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after scroll down at 227,345">

6. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after scroll down at 227,345">

7. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after scroll down at 227,345">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="the crown on main moves a running sleep's start: the final screen">
