# SinceRows · while asleep the first row is the last feed

✅ **Holds.** With the sleep started at 3:53 PM, the first row read "Last fed" over "15m · 3:38 PM", then "16m · 3:38 PM" once the minute turned. Tapping it opened "Edit feed", which shows Today · Thu 24 Dec and the time 3:38 PM, the feed's time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: while asleep the first row is the last feed
Given a feed logged 15 minutes ago with Just the time, then a sleep started now
Then the first row reads "Last fed" over the clock minutes since the feed ("15m" right then, "16m" once the minute turns), " · " and the feed's time
And tapping it opens "Edit feed" at the feed's time
```

**Test data**

- typed “feed 15m”
- a feed with just the time, logged for 15 minutes ago (Thu 24 Dec, 3:38 PM) through the phone panel's Logs box ("feed 15m") and New: US
- a running sleep started at 3:53 PM with the app's Start sleep button

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 630,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “feed 15m”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m”">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 710,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 710,712">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,641">

9. after: click at 159,378<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,378">

10. after: click at 234,647<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 234,647">

11. after: wait 15 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 15 s">

**The screen it ended on**, after: click at 150,311

<img src="final.png" width="512" alt="while asleep the first row is the last feed: the final screen">
