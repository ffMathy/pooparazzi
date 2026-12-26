# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** With a sleep running since 12:49 AM (Main said "Asleep 5m"), logging a food feed showed Logged reading "Food at 12:54 AM", the time then, over "Woke up too". After Logged closed, Main's sleep edge button reads "Start sleep" with the state "Awake since 12:54 AM", the same time as the feed ("Last feed, food, just now, at 12:54 AM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed during a sleep wakes the baby too
Given a sleep that started 5 minutes ago
When the parent logs a food feed and Logged closes
Then Logged read "Food at" the time now over "Woke up too"
And Main's sleep edge button reads "Start sleep", in the state "Awake since" the feed's time
```

**Test data**

- a sleep started on the watch, its start moved 5 minutes back to 12:49 AM on Time
- a food feed logged on the watch at 12:54 AM during that sleep

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 227,381<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,381">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. after: click at 572,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 572,712">

8. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 227,494">

9. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,494">

10. after: click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,494">

11. after: click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 840,712">

12. after: click at 572,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 572,712">

13. after: click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 840,712">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 227,381<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,381">

16. after: click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 155,324">

17. after: click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,508">

18. after: click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 950,712">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. after: click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 950,712">

22. after: click at 60,270<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 60,270">

23. after: click at 227,271<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,271">

24. after: click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,484">

25. after: click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
