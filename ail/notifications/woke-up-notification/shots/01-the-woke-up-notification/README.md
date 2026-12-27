# WokeUpNotification · the woke-up notification

✅ **Holds.** After one tap on Woke up at 2:30 AM, the shade showed "Woke up at 2:30 AM" over "Slept 21m · 2:09 AM – 2:30 AM", matching the shade's clock and the sleep's start. Expanded, it had the buttons −5M, −10M and −15M (the system draws labels in capitals, as the spec's look says). Dragging it sideways cleared it: the shade now reads "No notifications".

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

- typed “sleep 20m to now”
- a running sleep started 20 minutes before setup (2:09 AM), on a new US install
- notifications allowed for the app through its Settings
- the sleep ended at 2:30 AM with Woke up on its notification

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,490">

3. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.2 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.2 s after click at 359,712">

7. 👁 watched, click at 258,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 258,712">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 53,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 53,712">

10. after: click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 289,27">

11. after: scroll down at 160,450<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 160,450">

12. after: click at 159,189<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,189">

13. after: click at 281,116<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 281,116">

14. after: click at 53,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 53,712">

15. after: click at 258,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 258,712">

16. after: click at 286,114<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 286,114">

17. 👁 watched, 1.1 s after click at 77,201<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 77,201">

18. 👁 watched, 2.1 s after click at 77,201<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 77,201">

19. 👁 watched, click at 286,114<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 286,114">

20. after: click at 77,201<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 77,201">

21. 👁 watched, 0.6 s after drag from 60,131 to 300,131<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after drag from 60,131 to 300,131">

22. 👁 watched, 1.1 s after drag from 60,131 to 300,131<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after drag from 60,131 to 300,131">

23. 👁 watched, 1.6 s after drag from 60,131 to 300,131<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after drag from 60,131 to 300,131">

24. 👁 watched, 2.1 s after drag from 60,131 to 300,131<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after drag from 60,131 to 300,131">

**The screen it ended on**, after: drag from 60,131 to 300,131

<img src="final.png" width="512" alt="the woke-up notification: the final screen">
