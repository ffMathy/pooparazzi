# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep at 7:42 PM, the receipt offered "Expected 7:30 PM" (wake-up at 7:17 PM + 15 min, to the nearest 5 minutes). After one tap on it, the time line reads "7:30 PM · was 7:42 PM", Expected is picked with a check, and the Lamp behind the sheet reads "Asleep", 12m, since 7:30 PM.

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

- typed “sleep 1d 19:00 to 1d 19:15; sleep 1d 19…”
- 15-minute sleeps at 19:00, 19:30 and 20:00 on each of the two days before today
- 15-minute sleeps at 19:00 and 19:30 three days ago
- a sleep today from 40 to 25 minutes ago, ending at 7:17 PM
- a sleep started at 7:42 PM with Start sleep, then moved to 7:30 PM with Expected

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 19:00 to 1d 19:15; sleep 1d 19…” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 19:00 to 1d 19:15; sleep 1d 19…” at 630,490">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 957,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 957,497">

5. after: type “sleep 1d 19:00 to 1d 19:15; sleep 1d 19…” at 630,497<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 1d 19:00 to 1d 19:15; sleep 1d 19…” at 630,497">

6. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 3.7 s after click at 359,712">

7. 👁 watched, click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 159,641">

8. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,641">

9. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 159,641">

10. 👁 watched, click at 159,378<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,378">

11. after: click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 359,712">

12. 👁 watched, 1.1 s after click at 97,592<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 97,592">

13. 👁 watched, 2.1 s after click at 97,592<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 97,592">

**The screen it ended on**, after: click at 97,592

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
