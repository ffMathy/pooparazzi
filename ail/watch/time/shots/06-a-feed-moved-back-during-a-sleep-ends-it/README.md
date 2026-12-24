# WatchTime · a feed moved back during a sleep ends it at the moved time

✅ **Holds.** After −5m twice and Done, Logged read "Food at 7:23 AM" (10 minutes before the 7:33 log) over "Woke up too". Once Logged closed, Main's sleep edge button reads "Start sleep", with the state "Awake since 7:23 AM", the moved time. Not judged, as this scenario doesn't state it: the rows read "11m" while the watch's clock shows 7:33.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed moved back during a sleep ends it at the moved time
Given a sleep that started 20 minutes ago, and Logged for a food feed logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done, and Logged closes
Then Logged read "Food at" the time 10 minutes ago over "Woke up too"
And Main's sleep edge button reads "Start sleep", in the state "Awake since" the moved time
```

**Test data**

- a fresh watch (New watch), with the phone out of reach
- a sleep started at 7:32 AM, its start moved back 20 minutes to 7:12 AM through Main's Asleep title
- a food feed logged at 7:33 AM during that sleep, moved back 10 minutes to 7:23 AM from its Logged
- the simulator's clock slowed while Logged and Time were open, then set back towards real time so Logged could close

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: wait 6 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 6 s">

5. after: click at 228,191<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 228,191">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,508">

11. after: click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,271">

12. after: click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,484">

13. after: click at 227,359<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,359">

14. after: click at 571,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 571,712">

15. after: click at 227,494<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,494">

16. after: wait 6 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 6 s">

17. after: click at 228,191<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 228,191">

18. after: click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 155,324">

19. after: click at 155,324<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 155,324">

20. after: click at 155,324<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 155,324">

21. after: click at 155,324<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 155,324">

22. after: click at 227,508<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,508">

23. after: click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 840,712">

24. after: click at 227,271<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,271">

25. after: wait 0.5 s<br>
   <img src="step-25.png" width="512" alt="step 25: after: wait 0.5 s">

26. after: click at 227,359<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 227,359">

27. after: wait 0.5 s<br>
   <img src="step-27.png" width="512" alt="step 27: after: wait 0.5 s">

28. after: wait 0.5 s<br>
   <img src="step-28.png" width="512" alt="step 28: after: wait 0.5 s">

29. after: wait 0.5 s<br>
   <img src="step-29.png" width="512" alt="step 29: after: wait 0.5 s">

30. after: click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 840,712">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="a feed moved back during a sleep ends it at the moved time: the final screen">
