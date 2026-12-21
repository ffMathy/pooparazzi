# ForecastLines · Woke up says when the baby is expected to wake

✅ **Holds.** After tapping Start sleep, then Done, at 3:00 PM, the sleep button reads "Woke up" with the second line "1h 30m". TalkBack reads it as "Woke up, end sleep, wakes up in about 1 hour 30 minutes, around 4:30 PM", and 4:30 PM is 90 minutes after now (3:00 PM).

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
- sleeps 12:00 PM–1:30 PM and 3:00 PM–4:30 PM on Thu 17, Fri 18 and Sat 19 Dec (four, three and two days before Mon 21 Dec 3:00 PM), logged on a new US install
- a sleep started at 3:00 PM today

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 15…” at 640,518<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 15…” at 640,518">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 15…” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 4d 12:00 to 4d 13:30; sleep 4d 15…” at 640,527">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,641">

**The screen it ended on**, after: click at 233,648

<img src="final.png" width="512" alt="Woke up says when the baby is expected to wake: the final screen">
