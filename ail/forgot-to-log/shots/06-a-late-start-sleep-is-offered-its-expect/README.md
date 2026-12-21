# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep, the receipt offered "Expected 6:25 AM" under the nudges. The wake-up was at about 6:09 (25m before 6:34), and 15 minutes later rounded to the nearest 5 is 6:25. Tapping it made the time line read "6:25 AM · was 6:34 AM" with the chip picked (filled, with a check). The Lamp now reads "Asleep" with 6:25 AM ("Asleep, 10 minutes, since 6:25 AM").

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

- typed “sleep 3d 06:00 to 3d 06:15; sleep 3d 06…”
- New: US with logged sleeps of 15 minutes with 15 minutes awake between them, around 06:00–07:15: three on each of 1d and 2d ago, two on 3d ago
- a sleep today from 40 minutes ago to 25 minutes ago (ended about 6:09 AM, now 6:34 AM)

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 06:00 to 3d 06:15; sleep 3d 06…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 06:00 to 3d 06:15; sleep 3d 06…” at 640,526">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 956,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,527">

5. after: type “sleep 3d 06:00 to 3d 06:15; sleep 3d 06…” at 640,526<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 3d 06:00 to 3d 06:15; sleep 3d 06…” at 640,526">

6. after: click at 363,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 363,712">

7. after: click at 159,640<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,640">

**The screen it ended on**, after: click at 98,592

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
