# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** With a sleep running since 11:16 AM (Main read "Asleep 5m" at 11:21), logging a food feed showed Logged reading "Food at 11:21 AM" over "Woke up too". After Logged closed by itself, Main's sleep edge button reads "Start sleep" with the state "Awake since 11:21 AM", the feed's time (shown as 1m at 11:22).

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

- a sleep started on the watch, its start moved back to 11:16 AM (5 minutes before the feed)
- a food feed logged on the watch at 11:21 AM during that sleep

**Steps** (25)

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

7. after: click at 841,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 841,712">

8. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 841,712">

9. 👁 watched, click at 841,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 841,712">

10. after: click at 841,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 841,712">

11. after: wait 15 s, not the 240 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 15 s, not the 240 s asked for: a wait is at most 15 s, so a longer one takes several">

12. after: click at 228,191<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 228,191">

13. after: scroll up at 227,240<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll up at 227,240">

14. after: scroll up at 227,240<br>
   <img src="step-14.png" width="512" alt="step 14: after: scroll up at 227,240">

15. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,508">

16. 👁 watched, click at 227,271<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 227,271">

17. after: click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,508">

18. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 227,484">

19. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 227,484">

20. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after click at 227,484">

21. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 4.1 s after click at 227,484">

22. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 5.1 s after click at 227,484">

23. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 6.1 s after click at 227,484">

24. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 7.1 s after click at 227,484">

25. 👁 watched, 8.1 s after click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 8.1 s after click at 227,484">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
