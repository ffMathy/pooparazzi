# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep at 10:08 PM, the receipt offered "Expected 10:00 PM", which is 15 minutes after the 9:43 PM wake-up, to the nearest 5 minutes. One tap on it moved the start: the time line reads "10:00 PM · was 10:08 PM", the chip is picked with a check, and the Lamp reads "Asleep", 8 m, since 10:00 PM.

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

- typed “sleep 3d 21:30 to 3d 21:45; sleep 3d 22…”
- Three days ago: sleeps 21:30 to 21:45 and 22:00 to 22:15
- Two days ago: sleeps 21:15 to 21:30, 21:45 to 22:00 and 22:15 to 22:30
- Yesterday: sleeps 21:15 to 21:30, 21:45 to 22:00 and 22:15 to 22:30
- Today: a sleep from 40 to 25 minutes ago, which ended at 9:43 PM
- A running sleep started at 10:08 PM, moved to 10:00 PM with Expected

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 21:30 to 3d 21:45; sleep 3d 22…” at 620,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 21:30 to 3d 21:45; sleep 3d 22…” at 620,496">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 956,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,497">

5. after: type “sleep 3d 21:30 to 3d 21:45; sleep 3d 22…” at 620,496<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “sleep 3d 21:30 to 3d 21:45; sleep 3d 22…” at 620,496">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,641">

8. after: click at 159,378<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,378">

**The screen it ended on**, after: click at 102,592

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
