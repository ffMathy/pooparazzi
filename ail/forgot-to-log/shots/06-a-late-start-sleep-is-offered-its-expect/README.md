# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep, the Sleep started receipt offered "Expected 12:35 AM". The last sleep ended 25 minutes ago, at 12:18 AM, and 12:18 + 15 min rounds to 12:35. Tapping it changed the time line to "12:35 AM · was 12:43 AM" (12:43 AM is now) and the chip shows as picked with a check. The Lamp reads "Asleep" 8 m since 12:35 AM.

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

- typed “sleep 3d 00:00 to 3d 00:15; sleep 3d 00…”
- sleeps of 15 min with 15 min awake: two on day -3 (00:00, 00:30), three each on days -2 and -1 (00:00, 00:30, 01:00), on a fresh US install
- a sleep today from 40 minutes ago to 25 minutes ago

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 00:00 to 3d 00:15; sleep 3d 00…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 00:00 to 3d 00:15; sleep 3d 00…” at 640,526">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 956,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,527">

5. after: type “sleep 3d 00:00 to 3d 00:15; sleep 3d 00…” at 640,526<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 3d 00:00 to 3d 00:15; sleep 3d 00…” at 640,526">

6. after: click at 364,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 364,712">

7. 👁 watched, 1.1 s after click at 159,640<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 159,640">

8. 👁 watched, 2.1 s after click at 159,640<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 159,640">

9. 👁 watched, click at 102,592<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 102,592">

10. 👁 watched, 1.1 s after click at 102,592<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 102,592">

11. 👁 watched, 2.1 s after click at 102,592<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 102,592">

**The screen it ended on**, after: click at 159,640

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
