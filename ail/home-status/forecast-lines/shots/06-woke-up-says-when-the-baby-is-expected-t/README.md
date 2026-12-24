# ForecastLines · Woke up says when the baby is expected to wake

✅ **Holds.** After Start sleep and Done, the sleep button (now "Woke up") has the second line "1h 30m", and the screen reader list reads "Woke up, end sleep, wakes up in about 1 hour 30 minutes, around 12:24 PM"; the sleep started just now at 10:54 AM, so 12:24 PM is 90 minutes from now.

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
- six past sleeps: 12:00 PM to 1:30 PM and 3:00 PM to 4:30 PM on each of the days four, three and two days ago
- a running sleep started at 10:54 AM with Start sleep, then Done

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 15…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 15…” at 630,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 15…”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 15…”">

5. 👁 watched, 3.2 s after click at 358,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 358,712">

6. 👁 watched, 6.1 s after click at 358,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 358,712">

7. 👁 watched, click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,641">

8. after: click at 358,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 358,712">

9. after: click at 159,378<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,378">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="Woke up says when the baby is expected to wake: the final screen">
