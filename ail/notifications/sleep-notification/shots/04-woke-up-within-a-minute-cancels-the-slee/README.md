# SleepNotification · Woke up within a minute cancels the sleep

✅ **Holds.** Woke up was tapped on the "Asleep" notification less than a minute after the sleep started. The shade then showed "No notifications" (no "Woke up at" notification followed), and Home now reads "Awake" with its sleep button reading "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Woke up within a minute cancels the sleep
Given notifications allowed, and a sleep started a few seconds ago
When the parent taps Woke up on its notification
Then the shade shows no notification, and Home's sleep button reads "Start sleep"
```

**Test data**

- a sleep started on Home at 10:13 PM and cancelled within a minute by Woke up on its notification
- an earlier sleep of about 20 minutes, left by a previous scenario (Today shows 21m sleep); its leftover notification was swiped away before starting

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 258,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 258,712">

3. after: drag from 80,114 to 300,114<br>
   <img src="step-03.png" width="512" alt="step 3: after: drag from 80,114 to 300,114">

4. after: click at 53,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 53,712">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

6. after: click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 258,712">

7. after: click at 77,201<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 77,201">

8. after: click at 53,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 53,712">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="Woke up within a minute cancels the sleep: the final screen">
