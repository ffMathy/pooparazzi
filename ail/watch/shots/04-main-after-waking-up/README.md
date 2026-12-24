# Watch · main after waking up

✅ **Holds.** Back on Main after Woke up at 4:54 PM, the sleep edge button reads "Start sleep" over the history icon and "just now" (the clock still shows 4:54), and it is spoken "Start sleep · Awake since 4:54 PM". The title line is empty: only the system time 4:54 is above the Feed row, and the screen reader reads no title.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main after waking up
Given a sleep that started 10 minutes ago and has just ended with Woke up
When the parent is back on Main
Then the sleep edge button reads "Start sleep" over how long awake in clock minutes ("just now" within the wake-up's minute), in the state "Awake since" the wake-up's time
And the title line says nothing
```

**Test data**

- a fresh watch with no feeds or diapers logged
- a sleep started on the watch, its start set back 10 minutes to 4:43 PM, ended with Woke up at 4:54 PM (slept 11m)

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,382">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 229,191<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 229,191">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

9. after: click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,508">

10. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,480">

11. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,480">

12. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 227,480">

13. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 227,480">

14. 👁 watched, 2.6 s after click at 227,480<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 227,480">

15. 👁 watched, 3.1 s after click at 227,480<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 227,480">

**The screen it ended on**, after: click at 227,480

<img src="final.png" width="512" alt="main after waking up: the final screen">
