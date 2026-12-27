# WatchTile · the tile shows the last feed and diaper

❌ **Does not hold.** After a food feed and then a pee were logged on the watch a moment ago (2:52 AM), the Tile's title reads "Pee 3d 17h ago", spoken "Last diaper, pee, 3 days 17 hours ago"; the scenario says "Pee just now" or "Pee 1m ago". The Feed and Diaper rows also show "3d 17h", while they are spoken "Feed. Last feed 1 minute ago" and "Diaper. Last diaper 1 minute ago", so the shown and spoken times disagree. It was unchanged after a 2 s wait. A possible cause, not confirmed: the Tile's self-ticking times may count from a different clock than the app's set time, which could lie in the app or in the harness's tile renderer.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the tile shows the last feed and diaper
Given a food feed and then a pee logged on the watch a moment ago
When the parent swipes to the Tile
Then its title reads "Pee" and how long ago ("Pee just now", or "Pee 1m ago" once the minute has turned), spoken "Last diaper, pee," and that
And the rows read the same time since, spoken "Feed. Last feed" and "Diaper. Last diaper" and how long ago
```

**Test data**

- a food feed logged on the watch at 2:52 AM
- a pee diaper logged on the watch right after the feed

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,239<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,239">

3. after: click at 227,484<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,484">

4. after: click at 227,250<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,250">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 227,376<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,376">

7. after: click at 133,254<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 133,254">

8. after: click at 227,496<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,496">

9. after: click at 363,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 363,712">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="the tile shows the last feed and diaper: the final screen">
