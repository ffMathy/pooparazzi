# ForgotToLog · a late Start sleep is offered its expected start

✅ **Holds.** After Start sleep at 5:36 PM, with the last wake-up at 5:11 PM, the receipt offered "Expected 5:25 PM" (15 minutes after the wake-up, to the nearest 5 minutes). After one tap on it, the time line reads "5:25 PM · was 5:36 PM", Expected is picked, and the Lamp reads "Asleep", 12m, since 5:25 PM.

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

- typed “at 17:00; sleep 3d 16:15 to 3d 16:30; s…”
- 15-minute sleeps with 15 minutes awake between them at about this time of day: two three days ago, and three on each of the two days before today
- a sleep today from 40 to 25 minutes ago, ending at 5:11 PM
- a running sleep started with Start sleep at 5:36 PM, moved to 5:25 PM with Expected

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “at 17:00; sleep 3d 16:15 to 3d 16:30; s…” at 620,452<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “at 17:00; sleep 3d 16:15 to 3d 16:30; s…” at 620,452">

3. after: click at 357,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 357,712">

4. after: click at 680,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 680,712">

5. after: click at 785,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 785,712">

6. after: click at 785,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 785,712">

**The screen it ended on**, after: click at 785,712

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
