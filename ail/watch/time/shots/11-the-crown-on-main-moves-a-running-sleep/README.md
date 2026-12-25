# WatchTime · the crown on main moves a running sleep's start

✅ **Holds.** After one turn of the crown on Main, with a sleep running since 9:12 PM (30 minutes before the 9:42 clock), Time opened reading "Asleep" over "9:12 PM", the sleep's start, with no offset shown. The screen reader panel also reads "Asleep, 9:12 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown on main moves a running sleep's start
Given a sleep that started 30 minutes ago
When the parent turns the crown on Main
Then Time reads "Asleep" over the sleep's start
```

**Test data**

- a running sleep whose start was moved from 9:07 PM to 9:12 PM with +5m and Done, so it started 30 minutes before the 9:42 clock

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 228,191<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 228,191">

3. after: click at 299,324<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 299,324">

4. after: click at 299,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 299,324">

5. after: click at 227,508<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,508">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="the crown on main moves a running sleep's start: the final screen">
