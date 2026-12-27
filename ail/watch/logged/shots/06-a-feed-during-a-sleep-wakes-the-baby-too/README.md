# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** After tapping Food at 7:03 PM during the running sleep (Asleep 5m), Logged read "Food at 7:03 PM" over "Woke up too" (seen on the watched screens). Once Logged closed, Main's sleep edge button reads "Start sleep" with the state "Awake since 7:03 PM" (screen reader list), the same time as the feed ("Last feed, food, 1 minute ago, at 7:03 PM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed during a sleep wakes the baby too
Given a sleep that started 5 minutes ago
When the parent logs a food feed and Logged closes
Then Logged read "Food at" the time now over "Woke up too"
And Main's sleep edge button reads "Start sleep", in the state "Awake since" the feed's time
```

**Test data**

- typed “sleep 5m to now”
- a sleep started 5 minutes ago and still running (sleep 5m to now, from 6:58 PM), logged on the phone through the Logs box and New: US
- a food feed logged on the watch at 7:03 PM

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: type “sleep 5m to now” at 630,444<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “sleep 5m to now” at 630,444">

4. after: click at 357,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 357,712">

5. after: click at 951,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 951,712">

6. after: click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,271">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 227,484">

9. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,484">

10. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 227,484">

11. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 227,484">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
