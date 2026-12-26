# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep, the receipt offered "Expected 4:20 AM", which is the 4:06 AM wake-up plus 15 minutes, to the nearest 5. After one tap on it, the time line reads "4:20 AM · was 4:31 AM" (4:31 being the time now), Expected is picked, and the Lamp reads "Asleep", 12m, since 4:20 AM.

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

- typed “sleep 3d 04:00 to 3d 04:15; sleep 3d 04…”
- sleeps of 15 minutes at 04:00 and 04:30 three days ago
- sleeps of 15 minutes at 04:00, 04:30 and 05:00 on each of the two days before today
- a sleep today from 40 to 25 minutes ago, ending at 4:06 AM
- a running sleep started at 4:31 AM with Start sleep, then moved to 4:20 AM with Expected

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 04:00 to 3d 04:15; sleep 3d 04…” at 600,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 04:00 to 3d 04:15; sleep 3d 04…” at 600,490">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 957,498<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 957,498">

5. after: type “sleep 3d 04:00 to 3d 04:15; sleep 3d 04…” at 600,490<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 3d 04:00 to 3d 04:15; sleep 3d 04…” at 600,490">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,641">

8. after: click at 159,378<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,378">

**The screen it ended on**, after: click at 98,592

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
