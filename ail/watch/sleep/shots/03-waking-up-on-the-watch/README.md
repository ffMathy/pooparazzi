# WatchSleep · waking up on the watch

✅ **Holds.** After one tap on Woke up at 3:55 with Main at 'Asleep 10m', Logged read "Woke up at 3:55 AM" over "Slept 10m", spoken "Slept 10 minutes", with an Undo button. Once Logged closed by itself, the sleep edge button reads "Start sleep", and the screen reader reads "Start sleep · Awake since 3:55 AM", the time now.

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

- a sleep started on the watch at 3:53 AM, its start moved to 3:45 AM on the Time screen, so it was 10 minutes old at 3:55 AM

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: drag from 900,712 to 560,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: drag from 900,712 to 560,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after wait 1 s">

6. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after wait 1 s">

7. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after wait 1 s">

8. 👁 watched, click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 840,712">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. after: click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 840,712">

11. after: click at 228,191<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 228,191">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

13. after: scroll up at 227,240<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll up at 227,240">

14. after: click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,508">

15. after: wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

16. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 227,490">

17. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 227,490">

18. 👁 watched, 3.1 s after click at 227,490<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 227,490">

19. 👁 watched, 4.1 s after click at 227,490<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 227,490">

20. 👁 watched, 5.1 s after click at 227,490<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after click at 227,490">

21. 👁 watched, 6.1 s after click at 227,490<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 6.1 s after click at 227,490">

22. 👁 watched, 7.1 s after click at 227,490<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 7.1 s after click at 227,490">

23. 👁 watched, 8.1 s after click at 227,490<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 8.1 s after click at 227,490">

**The screen it ended on**, after: click at 227,490

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
