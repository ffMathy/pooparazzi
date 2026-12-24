# WatchTile · the tile shows the last feed and diaper

✅ **Holds.** After logging a food feed and then a pee, the Tile's title reads "Pee 1m ago", spoken "Last diaper, pee, 1 minute ago". The Feed and Diaper rows both read "1m", spoken "Feed. Last feed 1 minute ago" and "Diaper. Last diaper 1 minute ago".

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

- a food feed logged on the watch at 12:21 AM
- a pee diaper logged on the watch right after it, at 12:21 AM

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,239<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,239">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 76,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 76,712">

5. after: click at 227,483<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,483">

6. after: click at 227,250<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,250">

7. after: click at 76,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 76,712">

8. after: click at 227,376<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,376">

9. after: click at 132,254<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 132,254">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

**The screen it ended on**, after: click at 364,712

<img src="final.png" width="512" alt="the tile shows the last feed and diaper: the final screen">
