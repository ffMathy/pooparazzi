# SleepNotification · Woke up within a minute cancels the sleep

✅ **Holds.** With notifications allowed and a sleep started at 6:30 PM (notification "Asleep", &lt;1m), one tap on WOKE UP within the minute left the shade reading "No notifications", and Home's sleep button now reads "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Woke up within a minute cancels the sleep
Given notifications allowed, and a sleep started a few seconds ago
When the parent taps Woke up on its notification
Then the shade shows no notification, and Home's sleep button reads "Start sleep"
```

**Test data**

- a fresh US install with no baby name and no logs
- a sleep started at 6:30 PM on Home and cancelled within the minute from its notification

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 957,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 957,498">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 710,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 710,712">

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. after: click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 830,712">

10. after: click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 830,712">

11. after: click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 830,712">

12. after: click at 830,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 830,712">

13. after: click at 830,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="Woke up within a minute cancels the sleep: the final screen">
