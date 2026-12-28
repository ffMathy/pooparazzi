# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After tapping Undo on Logged ("Food at 7:04 PM" over "Woke up too"), Main is back: the title reads "Asleep 5m", the sleep edge button reads "Woke up" (5m, spoken "Asleep since 6:59 PM"), and the Feed row reads "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- a sleep started 5 minutes ago and still running (sleep 5m to now, since 6:59 PM), logged on the phone and synced to the watch
- a food feed logged on the watch at 7:04 PM during the sleep, then undone

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: click at 357,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 357,712">

4. after: click at 951,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 951,712">

5. after: click at 841,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 841,712">

6. after: click at 951,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 951,712">

7. after: click at 951,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 951,712">

8. after: click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,508">

**The screen it ended on**, after: click at 951,712

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
