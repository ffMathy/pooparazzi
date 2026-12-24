# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After logging a food feed during the sleep (Logged read "Food at 11:55 AM" over "Woke up too") and tapping Undo, Main's title reads "Asleep 5m" (asleep since 11:50 AM, clock 11:55), the sleep edge button reads "Woke up", and the Feed row reads "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- a sleep started on the watch at 11:55 AM, its start moved back to 11:50 AM on Time so it was 5 minutes old
- a food feed logged at 11:55 AM during that sleep, then taken back with Undo

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

6. after: drag from 900,712 to 520,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: drag from 900,712 to 520,712">

7. after: click at 912,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 912,712">

8. after: click at 240,382<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 240,382">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,508">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: click at 340,270<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 340,270">

13. after: click at 227,271<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,271">

14. after: click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,484">

15. after: click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
