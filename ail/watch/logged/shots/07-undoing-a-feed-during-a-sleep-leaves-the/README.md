# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After logging a food feed during the sleep (Logged read "Food at 8:51 AM" over "Woke up too") and tapping Undo, Main is back: the title reads "Asleep 5m" (since 8:46 AM, now 8:51), the sleep edge button reads "Woke up", and the Feed row reads "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- a sleep started on the watch, its start moved to 8:46 AM, 5 minutes before the watch's time of 8:51
- a food feed logged at 8:51 AM during that sleep, then taken back with Undo

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 240,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 240,382">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. after: drag from 900,712 to 560,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: drag from 900,712 to 560,712">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. after: click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 950,712">

10. after: click at 240,382<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 240,382">

11. after: click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 155,324">

12. after: click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,508">

13. after: click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 950,712">

14. after: click at 227,250<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,250">

15. after: click at 240,191<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 240,191">

16. after: scroll up at 227,240<br>
   <img src="step-16.png" width="512" alt="step 16: after: scroll up at 227,240">

17. after: click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 950,712">

18. after: click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,508">

19. after: click at 227,271<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,271">

20. after: click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,484">

21. after: click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 950,712">

22. after: click at 227,508<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,508">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
