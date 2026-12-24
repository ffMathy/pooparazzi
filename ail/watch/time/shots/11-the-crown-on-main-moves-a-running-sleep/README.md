# WatchTime · the crown on main moves a running sleep's start

✅ **Holds.** With a sleep running since 5:26 PM (30 minutes before the watch's clock, 5:56), turning the crown on Main opened Time, which reads "Asleep" over "5:26 PM", the sleep's start, with −5m, +5m and Done below; the screen reader reads "Asleep, 5:26 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown on main moves a running sleep's start
Given a sleep that started 30 minutes ago
When the parent turns the crown on Main
Then Time reads "Asleep" over the sleep's start
```

**Test data**

- a running sleep whose start was moved to 5:26 PM, 30 minutes before the clock's 5:56, through Time and Done

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 228,191<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 228,191">

3. after: click at 299,324<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 299,324">

4. after: scroll down at 228,400<br>
   <img src="step-04.png" width="512" alt="step 4: after: scroll down at 228,400">

5. after: click at 228,508<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 228,508">

6. 👁 watched, 0.4 s after scroll down at 228,345<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.4 s after scroll down at 228,345">

7. 👁 watched, 0.7 s after scroll down at 228,345<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.7 s after scroll down at 228,345">

8. 👁 watched, 1 s after scroll down at 228,345<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1 s after scroll down at 228,345">

9. 👁 watched, 1.3 s after scroll down at 228,345<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.3 s after scroll down at 228,345">

10. 👁 watched, 1.6 s after scroll down at 228,345<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after scroll down at 228,345">

**The screen it ended on**, after: scroll down at 228,345

<img src="final.png" width="512" alt="the crown on main moves a running sleep's start: the final screen">
