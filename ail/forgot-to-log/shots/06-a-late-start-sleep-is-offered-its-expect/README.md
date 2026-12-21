# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep, the receipt offered "Expected 2:35 PM", which is 15 minutes after today's sleep ended at 2:20 PM (25 minutes before now, 2:45 PM). Tapping it made the time line read "2:35 PM · was 2:45 PM" with Expected shown picked. The Lamp now reads "Asleep" for 10m since 2:35 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a late Start sleep is offered its expected start
Given sleeps of 15 minutes with 15 minutes awake between them at about this time of day, three on each of the two days before today and two on the day before those, and a sleep today that ended 25 minutes ago
When the parent taps Start sleep
Then the receipt offers "Expected" with the time 15 minutes after that wake-up, to the nearest 5 minutes
And a tap on it moves the sleep's start there: the time line reads it followed by "was" and the time now, and the Lamp reads "Asleep" since then
```

**Test data**

- typed “sleep 3d 14:00 to 3d 14:15; sleep 3d 14…”
- sleeps of 15 minutes with 15 minutes awake between them at about 14:00–15:15: three on each of the two days before today, two on the day before those
- a sleep today from 45 minutes ago to 25 minutes ago (2:00–2:20 PM)

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 14:00 to 3d 14:15; sleep 3d 14…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 14:00 to 3d 14:15; sleep 3d 14…” at 640,526">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: type “sleep 3d 14:00 to 3d 14:15; sleep 3d 14…” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 3d 14:00 to 3d 14:15; sleep 3d 14…” at 640,526">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: click at 956,527<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 956,527">

7. after: type “sleep 3d 14:00 to 3d 14:15; sleep 3d 14…” at 640,526<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “sleep 3d 14:00 to 3d 14:15; sleep 3d 14…” at 640,526">

8. after: click at 363,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 363,712">

9. after: click at 159,640<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,640">

**The screen it ended on**, after: click at 97,593

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
