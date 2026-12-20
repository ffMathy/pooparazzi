# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep, the receipt offered "Expected 2:50 AM", 15 minutes after today's wake-up at 2:35 AM. A tap on it picked it, and the time line now reads "2:50 AM · was 3:02 AM". The Lamp reads "Asleep", 12m, since 2:50 AM (TalkBack: "Asleep, 12 minutes, since 2:50 AM").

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

- typed “sleep 3d 02:00 to 3d 02:15; sleep 3d 02…”
- sleeps of 15 minutes with 15 minutes awake between them around 02:00–02:45: three on each of the two days before today and two on the day before those
- a sleep today from 02:20 to 02:35, with now about 03:00

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 02:00 to 3d 02:15; sleep 3d 02…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 02:00 to 3d 02:15; sleep 3d 02…” at 640,526">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 160,641<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,641">

5. after: click at 956,527<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 956,527">

6. after: type “sleep 3d 02:00 to 3d 02:15; sleep 3d 02…” at 640,526<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “sleep 3d 02:00 to 3d 02:15; sleep 3d 02…” at 640,526">

7. after: click at 364,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 364,712">

8. after: click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,641">

9. after: click at 98,680<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 98,680">

**The screen it ended on**, after: click at 98,591

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
