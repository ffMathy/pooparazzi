# Watch · main after waking up

✅ **Holds.** Back on Main after Woke up (sleep 12:18 AM to 12:28 AM, slept 10m), the sleep edge button reads "Start sleep" over "just now" with the history icon, its spoken state is "Awake since 12:28 AM" (the wake-up's time, clock still 12:28), and the title line is empty, both on screen and in the screen reader list.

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

- a fresh watch with no feeds, no diapers and no baby name
- a sleep started at 12:18 AM (set 10 minutes back on the time screen) and ended with Woke up at 12:28 AM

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

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. after: click at 572,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 572,712">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. after: click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,494">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. after: click at 227,382<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,382">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

13. after: click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 155,324">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 227,250<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,250">

16. after: click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 950,712">

**The screen it ended on**, after: click at 227,236

<img src="final.png" width="512" alt="main after waking up: the final screen">
