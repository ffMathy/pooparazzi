# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep, the receipt offered "Expected 8:40 PM" (wake-up at 8:23 PM + 15 min = 8:38, to the nearest 5 minutes). After one tap on it, the time line reads "8:40 PM · was 8:48 PM", the chip shows a check, and the Lamp reads "Asleep", 8m, since 8:40 PM.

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

- typed “sleep 3d 20:00 to 3d 20:15; sleep 3d 20…”
- 15-minute sleeps 3 days ago at 20:00 and 20:30
- 15-minute sleeps 2 days ago at 20:00, 20:30 and 21:00
- 15-minute sleeps 1 day ago at 20:00, 20:30 and 21:00
- a sleep today from 40 to 25 minutes ago (woke at 8:23 PM)
- a running sleep started with Start sleep at 8:48 PM, moved to 8:40 PM with Expected

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 20:00 to 3d 20:15; sleep 3d 20…” at 620,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 20:00 to 3d 20:15; sleep 3d 20…” at 620,496">

3. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.7 s after click at 359,712">

4. 👁 watched, click at 957,497<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 957,497">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: type “sleep 3d 20:00 to 3d 20:15; sleep 3d 20…” at 620,496<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “sleep 3d 20:00 to 3d 20:15; sleep 3d 20…” at 620,496">

7. 👁 watched, click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 159,641">

8. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,641">

9. 👁 watched, click at 159,378<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 159,378">

10. after: click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 359,712">

11. 👁 watched, 1.1 s after click at 97,592<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 97,592">

12. 👁 watched, 2.1 s after click at 97,592<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 97,592">

**The screen it ended on**, after: click at 97,592

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
