# FeedWhileAsleep · a nudge to before the sleep began hides the note

✅ **Holds.** With a sleep running since 4:42 PM and the Feed sheet opened at 5:02 PM showing the note, tapping −15m then −10m made the time read "4:37 PM · was 5:02 PM" (25 minutes ago, before the sleep began) and "Woke up will be logged too" was gone. Tapping +5m made it read "4:42 PM · was 5:02 PM" and the note "Woke up will be logged too" is back under the nudges.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a nudge to before the sleep began hides the note
Given the Feed sheet opened during a sleep that started 20 minutes ago
When the parent taps −15m and then −10m
Then the time reads 25 minutes ago, before the sleep began, and "Woke up will be logged too" is gone
And a tap on +5m brings it back
```

**Test data**

- a running sleep started 20 minutes ago (4:42 PM, with the phone's time at 5:02 PM), logged with "sleep 20m to now" on a new US install

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.2 s after click at 359,712">

3. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.2 s after click at 359,712">

4. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 359,712">

5. 👁 watched, 8.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.2 s after click at 359,712">

6. 👁 watched, click at 86,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 86,553">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 52,348<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 52,348">

9. after: click at 124,348<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 124,348">

**The screen it ended on**, after: click at 267,372

<img src="final.png" width="512" alt="a nudge to before the sleep began hides the note: the final screen">
