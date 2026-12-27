# WatchFeed · the same feed twice within five seconds

✅ **Holds.** The second Feed row and Food taps, made within five seconds of the first log, showed Logged reading "Food at 7:35 PM" (the first feed's time) over "Already logged". The phone then showed only 1 feed (food, 7:35 PM), so no second feed was logged. With Logged closed, Main's Feed row reads "just now" at 7:35, spoken "Feed. Last feed, food, just now, at 7:35 PM".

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

- a fresh install of phone and watch with no feeds, first run skipped
- one food feed logged on the watch at 7:35 PM, on the 0.85 s step clock, a few steps before the repeated Feed row and Food taps

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: click at 357,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 357,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 951,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 951,712">

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. after: click at 951,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 951,712">

9. after: click at 951,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 951,712">

10. after: click at 75,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 75,712">

11. after: click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,271">

12. after: click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,484">

13. after: click at 951,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 951,712">

14. after: click at 494,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 494,712">

**The screen it ended on**, after: click at 951,712

<img src="final.png" width="512" alt="the same feed twice within five seconds: the final screen">
