# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep was tapped at 3:44 PM, the "Sleep started" receipt offered "Expected 3:35 PM": the last wake-up was 3:18 PM, plus 15 minutes is 3:33, which is 3:35 to the nearest 5 minutes. After one tap on it, the time line reads "3:35 PM · was 3:44 PM" and the Lamp reads "Asleep", 9m, since 3:35 PM.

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

- typed “sleep 3d 15:00 to 3d 15:15; sleep 3d 15…”
- sleeps of 15 minutes with 15 minutes awake between them: two three days ago (15:00 to 15:15, 15:30 to 15:45)
- three sleeps on each of the two days before today (14:45 to 15:00, 15:15 to 15:30, 15:45 to 16:00)
- a sleep today from 40 to 25 minutes before the app was started new, ending at 3:18 PM
- a running sleep started with Start sleep at 3:44 PM, moved to 3:35 PM with Expected

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 15:00 to 3d 15:15; sleep 3d 15…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 15:00 to 3d 15:15; sleep 3d 15…” at 630,496">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 957,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 957,497">

5. after: type “sleep 3d 15:00 to 3d 15:15; sleep 3d 15…” at 630,496<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 3d 15:00 to 3d 15:15; sleep 3d 15…” at 630,496">

6. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 3.2 s after click at 359,712">

7. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.1 s after click at 359,712">

8. 👁 watched, click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 159,641">

9. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 159,641">

10. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 159,641">

11. 👁 watched, click at 159,378<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 159,378">

12. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 159,378">

13. 👁 watched, click at 97,592<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 97,592">

14. 👁 watched, 1.1 s after click at 97,592<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 97,592">

15. 👁 watched, 2.1 s after click at 97,592<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 97,592">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
