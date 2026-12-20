# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After tapping Start sleep, the receipt offered "Expected 5:35 AM": the wake-up was about 5:17 (25 min before ~5:42) plus 15 min is ~5:32, which rounds to 5:35 when past 5:32:30. Tapping it moved the start there. The time line reads "5:35 AM · was 5:43 AM", the chip shows as picked with a check, and the Lamp reads "Asleep 8m" since 5:35 AM.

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

- typed “sleep 3d 05:00 to 3d 05:15; sleep 3d 05…”
- sleeps of 15 min with 15 min awake: 05:00–05:15, 05:30–05:45, 06:00–06:15 on 2 and 1 days ago, two such sleeps 3 days ago, and a sleep today that ended 25 minutes ago

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 05:00 to 3d 05:15; sleep 3d 05…” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 05:00 to 3d 05:15; sleep 3d 05…” at 640,519">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 956,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,527">

5. after: type “sleep 3d 05:00 to 3d 05:15; sleep 3d 05…” at 640,527<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 3d 05:00 to 3d 05:15; sleep 3d 05…” at 640,527">

6. after: click at 363,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 363,712">

7. after: click at 159,640<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,640">

**The screen it ended on**, after: click at 98,592

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
