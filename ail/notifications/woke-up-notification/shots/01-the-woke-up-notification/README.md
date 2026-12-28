# WokeUpNotification · the woke-up notification

✅ **Holds.** After one tap on Woke up at 10:15 PM, the shade showed "Woke up at 10:15 PM" over "Slept 21m · 9:54 PM – 10:15 PM". Expanded, it had the buttons −5M, −10M and −15M (the system draws labels in capitals). Swiping it sideways cleared it: the shade now says "No notifications".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the woke-up notification
Given notifications allowed, and a sleep started 20 minutes ago
When the parent taps Woke up on its notification
Then the shade shows "Woke up at" the time now, over "Slept" the sleep's length in clock minutes "·" its start "–" its end ("Slept 21m · 6:07 PM – 6:28 PM")
And it has the buttons "−5m", "−10m" and "−15m", and can be swiped away
```

**Test data**

- a running sleep started 20 minutes before install, at 9:54 PM (Logs: sleep 20m to now)
- notifications allowed for the app through its Settings

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 356,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 356,712">

3. after: click at 258,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 258,712">

4. after: click at 53,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 53,712">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: scroll down at 160,500<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 160,500">

7. after: click at 158,189<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 158,189">

8. after: click at 281,116<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 281,116">

9. after: click at 53,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 53,712">

10. after: click at 258,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 258,712">

11. after: click at 286,114<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 286,114">

12. after: wait 1.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1.5 s">

13. after: click at 286,114<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 286,114">

14. 👁 watched, 0.4 s after drag from 100,140 to 305,140<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.4 s after drag from 100,140 to 305,140">

15. 👁 watched, 0.7 s after drag from 100,140 to 305,140<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.7 s after drag from 100,140 to 305,140">

16. 👁 watched, 1 s after drag from 100,140 to 305,140<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1 s after drag from 100,140 to 305,140">

17. 👁 watched, 1.3 s after drag from 100,140 to 305,140<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.3 s after drag from 100,140 to 305,140">

18. 👁 watched, 1.6 s after drag from 100,140 to 305,140<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after drag from 100,140 to 305,140">

**The screen it ended on**, after: drag from 100,140 to 305,140

<img src="final.png" width="512" alt="the woke-up notification: the final screen">
