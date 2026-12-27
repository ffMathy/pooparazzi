# WatchSleep · waking up within a minute cancels the sleep on the watch

✅ **Holds.** After one tap on Woke up, a few seconds into the sleep and past the two-second guard, Logged read "Sleep cancelled" over "Slept &lt;1m", spoken "Slept less than a minute", with Undo and no time to change. Turning the crown there opened nothing, also after a further step. Now that Logged has closed, Main's edge button reads "Start sleep", and the screen reader list gives "Start sleep · button" with no state (no "Awake since").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: waking up within a minute cancels the sleep on the watch
Given a sleep started a few seconds ago, past the two seconds, its Logged closed
When the parent taps Woke up
Then Logged reads "Sleep cancelled" over how long it lasted in clock minutes: "Slept <1m", spoken "Slept less than a minute", or "Slept 1m" when it crossed a minute's turn (4:20:50 to 4:21:10), with Undo and no time to change
And turning the crown there opens nothing
And once Logged has closed, the sleep edge button reads "Start sleep" with no state, as no sleep is left
```

**Test data**

- typed “feed 1h”
- a fresh install with one feed logged 1 hour ago (5:54 PM) and no sleep
- a sleep started on the watch at 6:54 PM, its Logged closed with a tap on the background, then ended a few seconds later with Woke up

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: type “feed 1h” at 630,444<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “feed 1h” at 630,444">

4. after: click at 356,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 356,712">

5. after: click at 680,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 680,712">

6. after: click at 951,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 951,712">

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. after: click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 950,712">

9. after: click at 95,270<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 95,270">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: let 6 s pass<br>
   <img src="step-12.png" width="512" alt="step 12: after: let 6 s pass">

**The screen it ended on**, after: let 5 s pass

<img src="final.png" width="512" alt="waking up within a minute cancels the sleep on the watch: the final screen">
