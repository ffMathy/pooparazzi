# SleepNotification · the last feed shows in the expanded notification

✅ **Holds.** At 10:11 PM the expanded "Asleep" notification shows "Fed 16m ago · 9:55 PM · Food", which is the correct number of clock minutes since the 9:55 PM feed (one minute passed while notifications were being allowed), and "Today · 1 feed · 0 pee · 0 poop · 11m sleep", so Today counts 1 feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the last feed shows in the expanded notification
Given notifications allowed, a sleep running, and Food logged 15 minutes ago, before the sleep began
Then the expanded notification adds "Fed", the clock minutes since the feed, "ago ·" the feed's time "· Food" ("Fed 15m ago · 4:27 AM · Food" right then), and Today counts 1 feed
```

**Test data**

- typed “food 15m; sleep 10m to now”
- Food logged at 9:55 PM, 15 minutes before the install time of 10:10 PM
- a sleep started at 10:00 PM, still running
- notifications allowed through the app's Settings and the system's notification settings

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 15m; sleep 10m to now” at 630,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 15m; sleep 10m to now” at 630,451">

3. after: click at 357,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 357,712">

4. after: click at 258,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 258,712">

5. after: click at 53,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 53,712">

6. after: click at 289,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 289,27">

7. after: scroll down at 160,500<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 160,500">

8. after: click at 159,196<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,196">

9. after: click at 281,116<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 281,116">

10. after: click at 53,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 53,712">

11. after: click at 258,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 258,712">

**The screen it ended on**, after: click at 286,114

<img src="final.png" width="512" alt="the last feed shows in the expanded notification: the final screen">
