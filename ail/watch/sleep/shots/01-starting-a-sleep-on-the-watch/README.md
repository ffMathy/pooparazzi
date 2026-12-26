# WatchSleep · starting a sleep on the watch

✅ **Holds.** After one tap on Start sleep, Logged read "Asleep at 11:03 AM" with an Undo button (watched screens 1 to 5). Once it closed by itself, Main at 11:03 shows the title "Asleep &lt;1m" and the sleep edge button "Woke up", which the screen reader reads as "Woke up, end sleep · Asleep since 11:03 AM".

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

- a running sleep started on the watch at 11:03 AM, with no feeds or diapers logged

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,494">

4. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 227,494">

5. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 227,494">

6. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 227,494">

7. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 5.1 s after click at 227,494">

8. 👁 watched, 6.1 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 6.1 s after click at 227,494">

9. 👁 watched, 7.1 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 7.1 s after click at 227,494">

10. 👁 watched, 8.1 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 8.1 s after click at 227,494">

**The screen it ended on**, after: click at 227,494

<img src="final.png" width="512" alt="starting a sleep on the watch: the final screen">
