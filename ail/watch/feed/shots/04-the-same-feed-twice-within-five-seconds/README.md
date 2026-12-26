# WatchFeed · the same feed twice within five seconds

✅ **Holds.** Tapping the Feed row and Food again within five seconds showed Logged reading "Food at 1:37 AM" (the first feed's time) over "Already logged". Once Logged closed, Main at 1:38 shows the Feed row reading "1m", spoken "Feed. Last feed, food, 1 minute ago, at 1:37 AM": still the first feed, with no second one logged.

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

- a new watch with no logs, its clock stepped so both feeds fall within five seconds
- a food feed logged on the watch at 1:37 AM, then Feed and Food tapped again within five seconds

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 572,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 572,712">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

5. after: wait 0.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.5 s">

6. after: wait 0.3 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.3 s">

7. after: click at 227,271<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,271">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. after: click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,484">

10. after: click at 572,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 572,712">

11. after: click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 840,712">

12. after: wait 0.3 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.3 s">

13. after: wait 0.3 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 0.3 s">

14. after: wait 0.3 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 0.3 s">

15. after: wait 0.3 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 0.3 s">

16. after: wait 0.3 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 0.3 s">

17. after: click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 840,712">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="the same feed twice within five seconds: the final screen">
