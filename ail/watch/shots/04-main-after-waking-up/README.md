# Watch · main after waking up

✅ **Holds.** Back on Main after Woke up, the sleep edge button reads "Start sleep" over the history icon and "just now", and the screen reader gives its state as "Awake since 8:44 PM", the wake-up's time (the clock still shows 8:44). The title line is empty: nothing shows between the clock and the Feed row, and the screen reader lists only the Feed, Diaper and Start sleep buttons.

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
- a sleep started on the watch with its start set back 10 minutes to 8:34 PM, ended with Woke up at 8:44 PM

**Steps** (26)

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

7. after: drag from 900,712 to 560,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: drag from 900,712 to 560,712">

8. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 227,494">

9. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,494">

10. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 227,494">

11. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 227,494">

12. 👁 watched, 2.6 s after click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.6 s after click at 227,494">

13. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 227,494">

14. after: click at 227,494<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,494">

15. after: click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 840,712">

16. after: click at 572,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 572,712">

17. after: click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 840,712">

18. after: click at 227,494<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,494">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

20. after: click at 227,382<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,382">

21. after: click at 155,324<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 155,324">

22. after: click at 155,324<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 155,324">

23. after: click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 950,712">

24. after: click at 227,250<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,250">

25. after: click at 227,494<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,494">

26. after: click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 950,712">

**The screen it ended on**, after: click at 227,236

<img src="final.png" width="512" alt="main after waking up: the final screen">
