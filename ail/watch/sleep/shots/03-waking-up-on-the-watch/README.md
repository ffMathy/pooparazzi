# WatchSleep · waking up on the watch

✅ **Holds.** After one tap on Woke up, Logged read "Woke up at 12:38 AM" over "Slept 10m", spoken "Slept 10 minutes", with an Undo button. Once Logged closed by itself, the sleep edge button reads "Start sleep" with the state "Awake since 12:38 AM", and the watch clock shows 12:38.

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

- a sleep started on the watch at 12:38 AM, its start moved back 10 minutes to 12:28 AM in Time (-5m twice, then Done)

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: wait 2 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 2 s">

4. after: drag from 900,712 to 560,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: drag from 900,712 to 560,712">

5. after: click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,494">

6. after: wait 5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 5 s">

7. after: click at 228,191<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 228,191">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,508">

11. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,490">

12. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 227,490">

13. 👁 watched, 3.1 s after click at 227,490<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 227,490">

14. 👁 watched, 4.1 s after click at 227,490<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 4.1 s after click at 227,490">

15. 👁 watched, 5.1 s after click at 227,490<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 5.1 s after click at 227,490">

16. 👁 watched, 6.1 s after click at 227,490<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 6.1 s after click at 227,490">

17. 👁 watched, 7.1 s after click at 227,490<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 7.1 s after click at 227,490">

18. 👁 watched, 8.1 s after click at 227,490<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 8.1 s after click at 227,490">

19. 👁 watched, 9.1 s after click at 227,490<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 9.1 s after click at 227,490">

**The screen it ended on**, after: click at 227,490

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
