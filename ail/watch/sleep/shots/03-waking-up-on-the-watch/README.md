# WatchSleep · waking up on the watch

✅ **Holds.** After one tap on Woke up at 3:03 with the sleep at 10m, Logged read "Woke up at 3:03 AM" over "Slept 10m", spoken "Slept 10 minutes", with an Undo button (watched screens 1 to 5). Once Logged closed, the sleep edge button reads "Start sleep", spoken with the state "Awake since 3:03 AM", while the watch shows 3:03.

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

- a running sleep on the watch, its start moved in Time to 2:53 AM, 10 minutes before the wake-up at 3:03 AM

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 228,191<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 228,191">

4. after: click at 299,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 299,324">

5. after: click at 227,508<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,508">

6. after: wait 3 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 3 s">

7. after: click at 227,516<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,516">

8. after: click at 228,191<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 228,191">

9. after: scroll up at 227,240<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll up at 227,240">

10. after: scroll down at 227,240<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll down at 227,240">

11. after: click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,508">

12. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 227,490">

13. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 227,490">

14. 👁 watched, 3.1 s after click at 227,490<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 227,490">

15. 👁 watched, 4.1 s after click at 227,490<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 227,490">

16. 👁 watched, 5.1 s after click at 227,490<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 5.1 s after click at 227,490">

17. 👁 watched, 6.1 s after click at 227,490<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 6.1 s after click at 227,490">

18. 👁 watched, 7.1 s after click at 227,490<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 7.1 s after click at 227,490">

19. 👁 watched, 8.1 s after click at 227,490<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 8.1 s after click at 227,490">

**The screen it ended on**, after: click at 227,490

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
