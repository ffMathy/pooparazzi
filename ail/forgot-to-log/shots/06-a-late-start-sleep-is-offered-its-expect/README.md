# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep at 10:37 AM, with the last wake-up at 10:12 AM, the receipt offered "Expected 10:25 AM" (10:27 to the nearest 5 minutes). One tap on it moved the start: the time line reads "10:25 AM · was 10:37 AM", Expected is picked with a check, and the Lamp reads "Asleep", 12m, since 10:25 AM.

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

- typed “sleep 3d 10:00 to 3d 10:15; sleep 3d 10…”
- Sleeps 3 days ago: 10:00 to 10:15 and 10:30 to 10:45
- Sleeps 2 days ago and 1 day ago: 10:00 to 10:15, 10:30 to 10:45 and 11:00 to 11:15 on each day
- A sleep today from 40 to 25 minutes ago (ended 10:12 AM)
- A sleep started at 10:37 AM with Start sleep, moved to 10:25 AM with Expected

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 10:00 to 3d 10:15; sleep 3d 10…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 10:00 to 3d 10:15; sleep 3d 10…” at 630,496">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 957,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 957,497">

5. after: type “sleep 3d 10:00 to 3d 10:15; sleep 3d 10…” at 630,496<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 3d 10:00 to 3d 10:15; sleep 3d 10…” at 630,496">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. 👁 watched, 1.1 s after click at 159,640<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 159,640">

8. 👁 watched, 2.1 s after click at 159,640<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 159,640">

9. 👁 watched, click at 159,378<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 159,378">

10. after: click at 159,640<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,640">

11. 👁 watched, 1.1 s after click at 102,592<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 102,592">

12. 👁 watched, 2.1 s after click at 102,592<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 102,592">

13. 👁 watched, 3.1 s after click at 102,592<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 102,592">

**The screen it ended on**, after: click at 102,592

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
