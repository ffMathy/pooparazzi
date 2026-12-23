# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After Undo on the food feed's Logged ("Food at 8:40 PM" over "Woke up too"), Main is back. Its title reads "Asleep 5m" (spoken "Asleep, 5 minutes, since 8:35 PM"), the sleep edge button reads "Woke up", and the Feed row reads "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- a sleep started on a new watch, its start moved back 5 minutes to 8:35 PM on Time
- a food feed logged at 8:40 PM during that sleep, then undone

**Steps** (27)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,494">

4. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,494">

5. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,494">

6. after: click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,494">

7. after: click at 695,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 695,712">

8. after: click at 695,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 695,712">

9. after: click at 572,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 572,712">

10. 👁 watched, 0.5 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.5 s after click at 227,494">

11. 👁 watched, 0.9 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.9 s after click at 227,494">

12. 👁 watched, 1.3 s after click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.3 s after click at 227,494">

13. after: click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,494">

14. after: click at 227,382<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,382">

15. after: click at 572,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 572,712">

16. after: click at 695,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 695,712">

17. after: click at 227,494<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,494">

18. after: click at 825,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 825,712">

19. after: click at 227,382<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,382">

20. after: click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 155,324">

21. after: click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,508">

22. after: click at 825,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 825,712">

23. after: click at 340,230<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 340,230">

24. after: click at 227,271<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,271">

25. after: click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,484">

26. after: click at 825,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 825,712">

27. after: click at 240,508<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 240,508">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
