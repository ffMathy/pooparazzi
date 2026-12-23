# WatchComplications · complications after a feed and a pee

✅ **Holds.** At 11:26 PM, after a food feed and then a pee logged at 11:25 PM, the face shows "Since last feed" as "1m", spoken "Last feed 1 minute ago", and "Last diaper" as "1m" with the title "Pee", spoken "Last diaper, pee, 1 minute ago".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: complications after a feed and a pee
Given a food feed and then a pee logged on the watch a moment ago
When the parent looks at the face
Then "Since last feed" reads the time since the feed ("<1m", or "1m" once the minute has turned), spoken "Last feed" and how long ago
And "Last diaper" reads the time since the pee with the title "Pee", spoken "Last diaper, pee," and how long ago
```

**Test data**

- a food feed logged on the watch at 11:25 PM
- a pee diaper logged on the watch at 11:25 PM, after the feed

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,430<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,430">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,483<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,483">

5. after: click at 227,250<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,250">

6. after: click at 75,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 75,712">

7. after: click at 227,376<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,376">

8. after: click at 132,254<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 132,254">

9. after: click at 227,495<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,495">

**The screen it ended on**, after: click at 225,712

<img src="final.png" width="512" alt="complications after a feed and a pee: the final screen">
