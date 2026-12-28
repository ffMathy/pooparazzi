# WatchTime · a feed moved back during a sleep ends it at the moved time

✅ **Holds.** After −5m twice and Done, Logged read "Food at 7:08 PM" (10 minutes before the clock's 7:18) over "Woke up too". Once Logged closed, Main's sleep edge button reads "Start sleep", and the screen reader list reads "Start sleep · Awake since 7:08 PM", the moved time. The Feed row also reads 10m, last feed at 7:08 PM.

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

- typed “sleep 20m to now”
- a running sleep started at 6:57 PM, logged on the phone with "sleep 20m to now" (21 minutes old when the feed was logged)
- a food feed logged on the watch at 7:18 PM, moved back to 7:08 PM

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: type “sleep 20m to now” at 630,444<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “sleep 20m to now” at 630,444">

4. after: click at 357,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 357,712">

5. after: click at 951,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 951,712">

6. after: click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,271">

7. after: click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,484">

8. after: click at 227,336<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,336">

9. after: click at 494,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 494,712">

10. after: click at 357,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 357,712">

11. after: click at 951,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 951,712">

12. after: click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 840,712">

13. after: click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 950,712">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 950,712">

16. after: click at 155,324<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 155,324">

17. after: click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 950,712">

18. after: click at 155,324<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 155,324">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. after: click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 950,712">

22. after: click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 950,712">

23. after: click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 950,712">

24. after: click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="a feed moved back during a sleep ends it at the moved time: the final screen">
