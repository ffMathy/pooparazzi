# SleepNotification · the notification of a running sleep

✅ **Holds.** The shade shows "Asleep" over "21m · since 9:49 PM" at 10:10 PM. Expanded, it adds "Today · 0 feeds · 0 pee · 0 poop · 21m sleep". Its only action button is Woke up (drawn "WOKE UP"), and after a sideways swipe the notification is still there.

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

- a fresh US install with an unnamed baby and notifications allowed
- a running sleep started on Home at 10:09 PM and nudged back 20 minutes to 9:49 PM with -10m twice

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 357,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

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

9. after: click at 159,605<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,605">

10. after: click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,641">

11. after: click at 159,378<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,378">

12. after: click at 124,592<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 124,592">

13. after: click at 124,592<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 124,592">

14. after: click at 234,648<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 234,648">

15. after: click at 257,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 257,712">

16. after: click at 286,114<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 286,114">

**The screen it ended on**, after: drag from 60,152 to 300,152

<img src="final.png" width="512" alt="the notification of a running sleep: the final screen">
