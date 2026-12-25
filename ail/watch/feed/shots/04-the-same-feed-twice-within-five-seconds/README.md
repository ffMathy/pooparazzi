# WatchFeed · the same feed twice within five seconds

✅ **Holds.** After a food feed was logged at 4:01 AM, tapping the Feed row and Food again showed Logged reading "Food at 4:01 AM" over "Already logged". The phone's History lists only one Food at 4:01 AM, so no second feed was logged. With Logged closed, Main's Feed row reads "just now", spoken "Feed. Last feed, food, just now, at 4:01 AM", with the watch's clock still at 4:01.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same feed twice within five seconds
Given a food feed logged on the watch two seconds ago
When the parent taps the Feed row and Food again
Then Logged reads "Food at" the first feed's time over "Already logged", and no second feed is logged
And once Logged has closed, Main's Feed row still reads the first feed, how long since it in clock minutes ("just now" within its minute, "1m" once the minute turns)
```

**Test data**

- a watch reset with New watch, so it started with no feeds
- a food feed logged on the watch at 4:01 AM, with the simulator's clock set to 0.85 s a step
- a second Feed row and Food tap straight after it, which logged nothing new

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. after: click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,484">

6. after: click at 227,250<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,250">

7. after: click at 227,271<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,271">

8. after: click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,484">

9. after: click at 227,236<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,236">

10. after: click at 227,236<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,236">

11. after: click at 494,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 494,712">

12. after: click at 204,27<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 204,27">

13. after: wait 1.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 1.5 s">

**The screen it ended on**, after: click at 912,712

<img src="final.png" width="512" alt="the same feed twice within five seconds: the final screen">
