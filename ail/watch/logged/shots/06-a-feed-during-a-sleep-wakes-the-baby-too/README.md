# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** After logging a food feed during a sleep running since 11:49 AM, Logged read "Food at 11:54 AM" (the time then) over "Woke up too". Once Logged closed, Main's sleep edge button reads "Start sleep", with the state "Awake since 11:54 AM", the same time as the feed ("Last feed, food, 1 minute ago, at 11:54 AM").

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

- a new watch with no earlier logs
- a sleep started at 11:54 AM, its start moved to 11:49 AM so that it started 5 minutes ago
- a food feed logged at 11:54 AM during that sleep

**Steps** (24)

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

7. after: click at 227,191<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,191">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

9. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,508">

10. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,508">

11. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,508">

12. 👁 watched, click at 227,271<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 227,271">

13. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 227,271">

14. 👁 watched, click at 227,483<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 227,483">

15. 👁 watched, 0.9 s after click at 227,483<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.9 s after click at 227,483">

16. 👁 watched, 1.7 s after click at 227,483<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.7 s after click at 227,483">

17. 👁 watched, 2.5 s after click at 227,483<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.5 s after click at 227,483">

18. 👁 watched, 3.3 s after click at 227,483<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.3 s after click at 227,483">

19. 👁 watched, 4.1 s after click at 227,483<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 227,483">

20. 👁 watched, 4.9 s after click at 227,483<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.9 s after click at 227,483">

21. 👁 watched, 5.7 s after click at 227,483<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 5.7 s after click at 227,483">

22. 👁 watched, 6.5 s after click at 227,483<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 6.5 s after click at 227,483">

23. 👁 watched, 7.3 s after click at 227,483<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 7.3 s after click at 227,483">

24. 👁 watched, 8.1 s after click at 227,483<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 8.1 s after click at 227,483">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
