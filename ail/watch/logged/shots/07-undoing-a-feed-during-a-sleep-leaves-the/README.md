# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After logging a food feed (Logged read "Food at 11:41 PM" over "Woke up too") and tapping Undo, Undone showed and Main came back. Its title reads "Asleep 6m", spoken "Asleep, 6 minutes, since 11:35 PM", which is right for the watch's 11:41: the sleep still runs from its original start, and it read 5m when set up, before the clock minute moved on. The sleep edge button reads "Woke up" and the Feed row reads "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- typed “sleep 5m to now”
- a sleep started 5 minutes ago (11:35 PM), still running, made with the phone's New: US and "sleep 5m to now"
- a food feed logged on the watch at 11:41 PM during that sleep, then taken back with Undo

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: type “sleep 5m to now” at 630,496<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “sleep 5m to now” at 630,496">

4. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, click at 912,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 912,712">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 950,712">

13. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 950,712">

14. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
