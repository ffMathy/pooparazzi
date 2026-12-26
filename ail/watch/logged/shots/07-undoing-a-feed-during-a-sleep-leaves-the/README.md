# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After Undo on Logged ("Food at 6:57 PM" / "Woke up too"), Main's title reads "Asleep 6m" at 6:58 for the sleep that started at 6:52 PM. That is the right time since its start: it read 5m before the feed, and the clock minute turned meanwhile. The sleep edge button reads "Woke up" ("Asleep since 6:52 PM") and the Feed row reads "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- a sleep started on the watch, its start moved 5 minutes back to 6:52 PM
- a food feed logged at 6:57 PM during that sleep, then undone

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 841,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 841,712">

4. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,494">

5. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,494">

6. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 227,494">

7. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 227,494">

8. 👁 watched, 2.6 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 227,494">

9. 👁 watched, click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 950,712">

10. after: click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,494">

11. after: click at 227,382<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,382">

12. after: click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 950,712">

13. after: click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,508">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 227,155<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,155">

16. after: click at 227,271<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,271">

17. after: click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,484">

18. after: click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
