# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep at 5:45 AM, the receipt offered "Expected 5:35 AM", 15 minutes after the 5:20 wake-up. One tap on it moved the start there: the time line reads "5:35 AM · was 5:45 AM", Expected shows a check, and the Lamp reads "Asleep", 10m, since 5:35 AM.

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
- phone clock at Thu 24 Dec 05:45, US region, fresh install
- two 15-minute sleeps three days ago: 05:00 to 05:15 and 05:30 to 05:45
- three 15-minute sleeps on each of the two days before today: 05:00 to 05:15, 05:30 to 05:45 and 06:00 to 06:15
- a sleep today from 40 to 25 minutes ago (05:05 to 05:20)
- a sleep started at 05:45 with Start sleep, then moved to 05:35 with Expected

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 05:00 to 3d 05:15; sleep 3d 05…” at 620,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 05:00 to 3d 05:15; sleep 3d 05…” at 620,490">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 957,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 957,497">

5. after: type “sleep 3d 05:00 to 3d 05:15; sleep 3d 05…” at 620,490<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 3d 05:00 to 3d 05:15; sleep 3d 05…” at 620,490">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 159,641">

8. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,641">

9. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 159,641">

10. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 159,641">

11. 👁 watched, 2.6 s after click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 159,641">

12. 👁 watched, click at 159,378<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,378">

13. after: click at 159,641<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,641">

14. 👁 watched, 0.6 s after click at 98,592<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 98,592">

15. 👁 watched, 1.1 s after click at 98,592<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 98,592">

16. 👁 watched, 1.6 s after click at 98,592<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 98,592">

17. 👁 watched, 2.1 s after click at 98,592<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 98,592">

**The screen it ended on**, after: click at 98,592

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
