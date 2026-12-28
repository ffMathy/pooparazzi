# WatchFeed · logging food on the watch

✅ **Holds.** Feed type was opened by a Feed tap at 2:46 AM (title "Feed · 2:46 AM"). After tapping Food, Logged read "Food at 2:46 AM" with Undo. Once Logged had closed, Main at 2:50 shows the Feed row reading "4m", the clock minutes since the feed, and the screen reader list says "Feed. Last feed, food, 4 minutes ago, at 2:46 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging food on the watch
Given Feed type, opened just now
When the parent taps Food
Then Logged reads "Food at" the time of the Feed tap, with Undo
And once Logged has closed, the Feed row reads how long since the feed in clock minutes ("just now" within its minute), spoken "Feed. Last feed, food," that duration ", at" that time
```

**Test data**

- a food feed logged on the watch at 2:46 AM, from Main with no feeds yet

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 950,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 950,712">

3. after: click at 950,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 950,712">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: let 10 s pass<br>
   <img src="step-05.png" width="512" alt="step 5: after: let 10 s pass">

6. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 840,712">

7. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 840,712">

8. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 840,712">

9. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 4.1 s after click at 840,712">

10. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 5.1 s after click at 840,712">

11. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 6.1 s after click at 840,712">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="logging food on the watch: the final screen">
