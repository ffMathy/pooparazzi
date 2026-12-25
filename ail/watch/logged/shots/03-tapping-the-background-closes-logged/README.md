# WatchLogged · tapping the background closes logged

✅ **Holds.** With Logged open for a food feed about 1.6 s in (Undo live, arc only about a third drained, clock held in step mode), one tap on the background closed it. Main is back with the Feed row reading "just now" (spoken "Last feed, food, just now, at 2:52 PM"), above "No diapers yet" and "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a new watch with a food feed logged at 2:52 PM

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.5 s after click at 227,484">

5. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 227,484">

6. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.3 s after click at 227,484">

7. after: click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,484">

8. 👁 watched, 0.5 s after click at 90,250<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.5 s after click at 90,250">

9. 👁 watched, 0.9 s after click at 90,250<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.9 s after click at 90,250">

10. 👁 watched, click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 840,712">

11. after: click at 90,250<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 90,250">

12. after: click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 950,712">

**The screen it ended on**, after: click at 227,160

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
