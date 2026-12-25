# SleepNotification · the notification of a running sleep

✅ **Holds.** The shade shows "Asleep" over "20m · since 12:01 PM" at 12:21 PM. Expanded, it adds "Today · 0 feeds · 0 pee · 0 poop · 20m sleep". Its only action button is Woke up (drawn "WOKE UP"), and after a sideways drag the notification is still there.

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

- an unnamed baby on a fresh US install, with notifications allowed
- a running sleep started on Home at 12:21 PM and nudged 20 minutes back to 12:01 PM

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: click at 159,378<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,378">

8. after: click at 52,592<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 52,592">

9. after: click at 195,592<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 195,592">

10. after: click at 234,648<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 234,648">

11. after: click at 258,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 258,712">

12. after: click at 286,114<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 286,114">

**The screen it ended on**, after: drag from 80,150 to 300,150

<img src="final.png" width="512" alt="the notification of a running sleep: the final screen">
