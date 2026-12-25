# WatchTime · the crown on main moves a running sleep's start

✅ **Holds.** With Main showing "Asleep 30m" at 4:32, one turn of the crown opened Time, which reads "Asleep" over "4:02 AM", the sleep's start (30 minutes ago), with −5m, +5m and Done; the screen reader reads "Asleep, 4:02 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown on main moves a running sleep's start
Given a sleep that started 30 minutes ago
When the parent turns the crown on Main
Then Time reads "Asleep" over the sleep's start
```

**Test data**

- a running sleep whose start was moved to 4:02 AM through Time (+5m twice, Done), so it started 30 minutes ago at 4:32

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 228,191<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 228,191">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. 👁 watched, 0.6 s after click at 299,324<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 299,324">

5. 👁 watched, 1.1 s after click at 299,324<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 299,324">

6. 👁 watched, click at 299,324<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 299,324">

7. after: click at 299,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 299,324">

8. after: wait 1.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1.5 s">

9. after: wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

10. 👁 watched, 0.5 s after scroll down at 227,345<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.5 s after scroll down at 227,345">

11. 👁 watched, 0.9 s after scroll down at 227,345<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.9 s after scroll down at 227,345">

12. 👁 watched, 1.3 s after scroll down at 227,345<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.3 s after scroll down at 227,345">

13. 👁 watched, 1.7 s after scroll down at 227,345<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.7 s after scroll down at 227,345">

14. 👁 watched, 2.1 s after scroll down at 227,345<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after scroll down at 227,345">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="the crown on main moves a running sleep's start: the final screen">
