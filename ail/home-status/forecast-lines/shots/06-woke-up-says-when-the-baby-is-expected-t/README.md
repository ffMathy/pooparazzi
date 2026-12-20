# ForecastLines · Woke up says when the baby is expected to wake

✅ **Holds.** After Start sleep and Done, the sleep button shows "Woke up" with the second line "1h 30m". The screen reader reads it as "Woke up, end sleep, wakes up in about 1 hour 30 minutes, around 7:27 AM". The sleep started at 5:57 AM, so 7:27 AM is 90 minutes from then.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Woke up says when the baby is expected to wake
Given sleeps from 12:00 PM to 1:30 PM and from 3:00 PM to 4:30 PM two, three and four days ago
When the parent taps Start sleep, then Done
Then the sleep button's second line reads "1h 30m"
And it is spoken "wakes up in about 1 hour 30 minutes, around" the time 90 minutes from now
```

**Test data**

- typed “sleep 4d 12:00 to 4d 13:30; sleep 4d 15…”
- a new US install with sleeps 12:00–13:30 and 15:00–16:30 logged on each of 4, 3 and 2 days ago (Wed 16 to Fri 18 Dec)
- a sleep started now (5:57 AM, Sun 20 Dec) with Start sleep, then Done

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 15…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 15…” at 640,526">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 15…” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 15…” at 640,526">

5. after: click at 364,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 364,712">

6. after: click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,641">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

**The screen it ended on**, after: click at 233,648

<img src="final.png" width="512" alt="Woke up says when the baby is expected to wake: the final screen">
