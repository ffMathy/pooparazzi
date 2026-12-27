# WatchSleep · starting a sleep on the watch

✅ **Holds.** After one tap on Start sleep, Logged read "Asleep at 2:46 AM" with an Undo button (watched screens 1 to 10). Once it closed, Main at 2:46 shows the title "Asleep &lt;1m" and the sleep edge button "Woke up", which the screen reader reads as "Woke up, end sleep · Asleep since 2:46 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: starting a sleep on the watch
Given the baby is awake on Main
When the parent taps Start sleep
Then Logged reads "Asleep at" the time now, with Undo
And once Logged has closed, Main's title reads "Asleep" and how long in clock minutes ("Asleep <1m" within the start's minute) and the sleep edge button "Woke up", in the state "Asleep since" the time now
```

**Test data**

- a fresh install with the first run skipped and nothing logged, so the baby is awake on the watch's Main
- a sleep started on the watch at 2:46 AM, still running

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 951,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 951,712">

5. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,494">

6. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,494">

7. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 227,494">

8. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 227,494">

9. 👁 watched, 2.6 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 227,494">

10. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 227,494">

11. 👁 watched, 3.6 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.6 s after click at 227,494">

12. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.1 s after click at 227,494">

13. 👁 watched, 4.6 s after click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 4.6 s after click at 227,494">

14. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 5.1 s after click at 227,494">

15. 👁 watched, 5.6 s after click at 227,494<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 5.6 s after click at 227,494">

16. 👁 watched, 6.1 s after click at 227,494<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 6.1 s after click at 227,494">

17. 👁 watched, 6.6 s after click at 227,494<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 6.6 s after click at 227,494">

18. 👁 watched, 7.1 s after click at 227,494<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 7.1 s after click at 227,494">

19. 👁 watched, 7.6 s after click at 227,494<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 7.6 s after click at 227,494">

20. 👁 watched, 8.1 s after click at 227,494<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 8.1 s after click at 227,494">

**The screen it ended on**, after: click at 227,494

<img src="final.png" width="512" alt="starting a sleep on the watch: the final screen">
