# WatchLogged · tapping the background closes logged

✅ **Holds.** With Logged up for a food feed and past its first second (Undo and the time enabled), one tap on the background brought Main back: the Feed row reads "just now" (spoken "Feed. Last feed, food, just now, at 12:04 AM") at 12:04, within the feed's minute. The clock was stepped, so the five-second timeout did not close it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a fresh watch (New watch) with one food feed logged on the watch at 12:04 AM

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,484">

5. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,484">

6. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 227,484">

7. after: click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,484">

8. after: click at 841,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 841,712">

9. after: click at 572,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 572,712">

10. after: click at 841,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 841,712">

11. after: click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,271">

12. after: click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,484">

13. after: click at 953,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 953,712">

**The screen it ended on**, after: click at 90,250

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
