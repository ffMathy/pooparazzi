# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** The receipt offered "Expected 7:05 PM". The last sleep ended 25 minutes before 7:14 PM, at 6:49 PM, and 15 minutes after that is 7:04, which rounds to 7:05. After tapping it, the time line reads "7:05 PM · was 7:14 PM" and the chip shows a check, so it is picked. The Lamp reads "Asleep", "9 m", since 7:05 PM.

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

- typed “sleep 3d 18:45 to 3d 19:00; sleep 3d 19…”
- typed “sleep 3d 19:00 to 3d 19:15; sleep 3d 19…”
- typed “sleep 3d 18:30 to 3d 18:45; sleep 3d 19…”
- 15-minute sleeps with 15 minutes awake between them, around 18:30–19:15: two 3 days ago, three 2 days ago, three yesterday
- a sleep today from 40 minutes ago to 25 minutes ago (woke 6:49 PM, the time now being 7:14 PM)

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 18:45 to 3d 19:00; sleep 3d 19…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 18:45 to 3d 19:00; sleep 3d 19…” at 640,526">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 159,641<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,641">

5. after: type “sleep 3d 19:00 to 3d 19:15; sleep 3d 19…” at 640,526<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 3d 19:00 to 3d 19:15; sleep 3d 19…” at 640,526">

6. after: click at 363,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 363,712">

7. after: click at 956,527<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 956,527">

8. after: type “sleep 3d 18:30 to 3d 18:45; sleep 3d 19…” at 640,526<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “sleep 3d 18:30 to 3d 18:45; sleep 3d 19…” at 640,526">

9. after: click at 363,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 363,712">

10. after: click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,641">

**The screen it ended on**, after: click at 97,591

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
