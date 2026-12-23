# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** With a sleep running since 8:33 PM (clock 8:38), logging Food showed Logged reading "Food at 8:38 PM" over "Woke up too". After Logged closed by itself, Main's sleep edge button reads "Start sleep", with the spoken state "Awake since 8:38 PM", the feed's time.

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

- a sleep started on a new watch, its start set back 5 minutes to 8:33 PM
- a food feed logged on the watch at 8:38 PM during that sleep

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 250,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 250,382">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 228,191<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 228,191">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,508">

9. after: click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,271">

10. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,484">

11. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,484">

12. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 227,484">

13. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 227,484">

14. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 227,484">

15. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 227,484">

16. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.6 s after click at 227,484">

17. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 4.1 s after click at 227,484">

18. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.6 s after click at 227,484">

19. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 5.1 s after click at 227,484">

20. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.6 s after click at 227,484">

21. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 6.1 s after click at 227,484">

22. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 6.6 s after click at 227,484">

23. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 7.1 s after click at 227,484">

24. 👁 watched, 7.6 s after click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 7.6 s after click at 227,484">

25. 👁 watched, 8.1 s after click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 8.1 s after click at 227,484">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
