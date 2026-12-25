# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After Undo on the "Food at 8:58 PM" / "Woke up too" Logged, Undone showed and then Main came back: the title reads "Asleep 5m" (spoken "Asleep, 5 minutes, since 8:53 PM", watch at 8:58), the sleep edge button reads "Woke up", and the Feed row reads "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- a running sleep started at 8:53 PM, 5 minutes before the watch's 8:58 PM (started with Start sleep, its start then edited)
- a food feed logged at 8:58 PM during that sleep, taken back with Undo

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 912,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 912,712">

5. after: click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,494">

6. after: click at 227,382<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,382">

7. after: click at 75,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 75,712">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. after: wait 1.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1.5 s">

10. after: wait 1.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1.5 s">

11. after: wait 1.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1.5 s">

12. after: wait 1.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1.5 s">

13. after: wait 1.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 1.5 s">

14. after: wait 1.2 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 1.2 s">

15. after: wait 0.5 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 0.5 s">

16. after: wait 0.5 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 0.5 s">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
