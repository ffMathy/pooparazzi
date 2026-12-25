# WatchSleep · starting a sleep on the watch

✅ **Holds.** After tapping Start sleep, Logged read "Asleep at 3:08 PM" with an Undo button (watched screens 1-6). Once it closed by itself, Main at 3:08 shows the title "Asleep &lt;1m" and the sleep edge button "Woke up", read by the screen reader as "Woke up, end sleep · Asleep since 3:08 PM".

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

- a sleep started on the watch at 3:08 PM, still running

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. 👁 watched, 0.9 s after click at 227,495<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.9 s after click at 227,495">

4. 👁 watched, 1.7 s after click at 227,495<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.7 s after click at 227,495">

5. 👁 watched, 2.5 s after click at 227,495<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.5 s after click at 227,495">

6. 👁 watched, 3.3 s after click at 227,495<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 3.3 s after click at 227,495">

7. 👁 watched, 4.1 s after click at 227,495<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 4.1 s after click at 227,495">

8. 👁 watched, 4.9 s after click at 227,495<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 4.9 s after click at 227,495">

9. 👁 watched, 5.7 s after click at 227,495<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 5.7 s after click at 227,495">

10. 👁 watched, 6.5 s after click at 227,495<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 6.5 s after click at 227,495">

11. 👁 watched, 7.3 s after click at 227,495<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 7.3 s after click at 227,495">

12. 👁 watched, 8.1 s after click at 227,495<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 8.1 s after click at 227,495">

**The screen it ended on**, after: click at 227,495

<img src="final.png" width="512" alt="starting a sleep on the watch: the final screen">
