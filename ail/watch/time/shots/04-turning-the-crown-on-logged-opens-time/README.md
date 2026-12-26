# WatchTime · turning the crown on logged opens time

✅ **Holds.** Turning the crown on Logged ("Diaper at 11:33 AM") opened Time, which reads "Diaper" over "11:33 AM", the diaper's own time, with −5m, +5m and Done below.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: turning the crown on logged opens time
Given Logged for a plain diaper change logged just now
When the parent turns the crown
Then Time reads "Diaper" over the diaper's time
```

**Test data**

- a plain diaper change (neither Pee nor Poop) logged on the watch at 11:33 AM, after resetting with New watch

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,376">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

5. after: click at 227,495<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,495">

6. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after scroll down at 227,345">

7. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after scroll down at 227,345">

8. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after scroll down at 227,345">

9. 👁 watched, 2.1 s after scroll down at 227,345<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after scroll down at 227,345">

10. 👁 watched, 2.6 s after scroll down at 227,345<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.6 s after scroll down at 227,345">

11. 👁 watched, 3.1 s after scroll down at 227,345<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after scroll down at 227,345">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="turning the crown on logged opens time: the final screen">
