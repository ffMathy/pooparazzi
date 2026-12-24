# Watch · main after waking up

✅ **Holds.** Back on Main after Woke up, the sleep edge button reads "Start sleep" over the history icon and "just now" (the clock still says 11:46, the wake-up's minute), and the screen reader reads "Start sleep · Awake since 11:46 AM · button", matching the confirmation "Woke up at 11:46 AM". The title line is empty: only the system time 11:46 is above the Feed row, and the screen reader reads no title.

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

- a new watch with no feeds or diapers logged
- a sleep with its start set 10 minutes back to 11:35 AM, ended with Woke up at 11:46 AM (Slept 11m)

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,382">

5. after: click at 76,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 76,712">

6. after: click at 228,191<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 228,191">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 228,508<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 228,508">

11. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 227,480">

12. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,480">

13. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 227,480">

14. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 227,480">

15. 👁 watched, 2.6 s after click at 227,480<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.6 s after click at 227,480">

16. 👁 watched, 3.1 s after click at 227,480<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 227,480">

**The screen it ended on**, after: click at 227,480

<img src="final.png" width="512" alt="main after waking up: the final screen">
