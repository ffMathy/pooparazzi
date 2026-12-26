# SleepNotification · Woke up within a minute cancels the sleep

✅ **Holds.** Woke up was tapped on the "Asleep" notification while it still read &lt;1m. The shade then showed "No notifications", and Home's sleep button now reads "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Woke up within a minute cancels the sleep
Given notifications allowed, and a sleep started a few seconds ago
When the parent taps Woke up on its notification
Then the shade shows no notification, and Home's sleep button reads "Start sleep"
```

**Test data**

- a fresh US app with notifications allowed
- a sleep started on Home at 8:36 AM, cancelled within a minute by Woke up on its notification

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,498">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 160,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,641">

7. after: click at 159,378<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,378">

8. after: click at 257,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 257,712">

9. after: click at 286,114<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 286,114">

10. after: wait 1.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1.5 s">

11. after: click at 53,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 53,712">

**The screen it ended on**, after: click at 234,648

<img src="final.png" width="512" alt="Woke up within a minute cancels the sleep: the final screen">
