# WatchSleep · waking up on the watch

✅ **Holds.** After one tap on Woke up at 6:59, Logged read "Woke up at 6:59 AM" over "Slept 10m", spoken "Slept 10 minutes", with an enabled Undo button. Once Logged closed, Main's edge button reads "Start sleep", spoken with the state "Awake since 6:59 AM", the time of the tap (the clock has since turned to 7:00).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: waking up on the watch
Given a sleep that started 10 minutes ago
When the parent taps Woke up
Then Logged reads "Woke up at" the time now over "Slept 10m", spoken "Slept 10 minutes", with Undo
And once Logged has closed, the sleep edge button reads "Start sleep", in the state "Awake since" the time now
```

**Test data**

- a sleep started on the watch at 6:59 AM, its start moved back 10 minutes to 6:49 AM in Time, so Main read "Asleep 10m"

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: drag from 840,712 to 540,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: drag from 840,712 to 540,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: drag from 840,712 to 540,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: drag from 840,712 to 540,712">

6. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,494">

7. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 227,494">

8. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 227,494">

9. after: click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,494">

10. after: click at 227,190<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,190">

11. after: wait 1.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1.5 s">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

13. after: click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 155,324">

14. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 227,508">

15. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,508">

16. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 227,508">

17. 👁 watched, click at 227,480<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 227,480">

18. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 227,480">

19. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 227,480">

20. 👁 watched, 3.1 s after click at 227,480<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after click at 227,480">

21. 👁 watched, 4.1 s after click at 227,480<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 4.1 s after click at 227,480">

22. 👁 watched, 5.1 s after click at 227,480<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 5.1 s after click at 227,480">

23. 👁 watched, 6.1 s after click at 227,480<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 6.1 s after click at 227,480">

24. 👁 watched, 7.1 s after click at 227,480<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 7.1 s after click at 227,480">

25. 👁 watched, 8.1 s after click at 227,480<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 8.1 s after click at 227,480">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
