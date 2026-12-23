# WatchLogged · tapping the background closes logged

❌ **Does not hold.** Tapping the background did close Logged and bring Main back, with the bezel arc only about half drained. But the Feed row reads "just now" while Main's clock shows 2:45 and the screen reader gives the feed's time as 2:44 PM ("Last feed, food, just now, at 2:44 PM"). It stayed that way on every screen watched over about 2 seconds. The scenario says the row reads how long since the feed in clock minutes, with "just now" only within the feed's own minute, so at 2:45 it should read 1 minute ("1m").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a food feed logged on the watch at 2:44 PM, its Logged closed by tapping the background

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.3 s after wait 0.1 s<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.3 s after wait 0.1 s">

3. 👁 watched, 0.6 s after wait 0.1 s<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after wait 0.1 s">

4. 👁 watched, 0.8 s after wait 0.1 s<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.8 s after wait 0.1 s">

5. 👁 watched, 1.1 s after wait 0.1 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after wait 0.1 s">

6. 👁 watched, 1.3 s after wait 0.1 s<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after wait 0.1 s">

7. 👁 watched, wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 1 s">

8. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after wait 1 s">

9. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after wait 1 s">

10. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after wait 1 s">

11. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after wait 1 s">

**The screen it ended on**, after: wait 0.1 s

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
