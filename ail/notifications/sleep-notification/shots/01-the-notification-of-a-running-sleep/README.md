# SleepNotification · the notification of a running sleep

✅ **Holds.** The shade shows "Asleep" over "21m · since 2:01 AM" (it is 2:22 AM). Expanded, it adds "Today · 0 feeds · 0 pee · 0 poop · 21m sleep". Its only action button is WOKE UP, and after a sideways swipe the notification is still in the shade, unchanged.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the notification of a running sleep
Given notifications allowed, and a sleep started on Home and nudged 20 minutes back
Then the shade shows "Asleep" over how long it has run in clock minutes and since when ("21m · since 6:07 PM")
And expanded it adds "Today · 0 feeds · 0 pee · 0 poop ·" and that duration, then "sleep"
And it has one button, Woke up, and cannot be swiped away
```

**Test data**

- a sleep started on Home at 2:21 AM and nudged 20 minutes back to 2:01 AM (-15m, then -5m), still running
- notifications allowed at the system prompt, for one unnamed baby (details skipped in onboarding)

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 159,605<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,605">

4. after: click at 159,605<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,605">

5. after: click at 159,605<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,605">

6. after: click at 159,605<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,605">

7. after: click at 159,605<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,605">

8. after: click at 159,605<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,605">

9. after: wait 2 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 2 s">

10. after: click at 159,378<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,378">

11. after: click at 52,592<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 52,592">

12. after: click at 195,592<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 195,592">

13. after: click at 234,648<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 234,648">

14. after: click at 258,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 258,712">

15. after: click at 286,114<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 286,114">

16. 👁 watched, 0.6 s after drag from 60,150 to 300,150<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after drag from 60,150 to 300,150">

17. 👁 watched, 1.1 s after drag from 60,150 to 300,150<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after drag from 60,150 to 300,150">

18. 👁 watched, 1.6 s after drag from 60,150 to 300,150<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after drag from 60,150 to 300,150">

19. 👁 watched, 2.1 s after drag from 60,150 to 300,150<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after drag from 60,150 to 300,150">

**The screen it ended on**, after: drag from 60,150 to 300,150

<img src="final.png" width="512" alt="the notification of a running sleep: the final screen">
