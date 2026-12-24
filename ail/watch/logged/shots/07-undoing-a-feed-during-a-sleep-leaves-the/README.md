# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After Undo on Logged ("Food at 10:08 PM" over "Woke up too"), Main's title reads "Asleep 6m" at 10:09 for the sleep running since 10:03 PM (it read "Asleep 5m" at 10:08, before the feed was logged), the sleep edge button reads "Woke up", and the Feed row reads "No feeds yet".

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
- a running sleep that started 5 minutes ago (10:03 PM), made on the phone with New: US and the Logs box set to "sleep 5m to now"
- a food feed logged on the watch at 10:08 PM during that sleep, then undone

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. after: type “sleep 5m to now” at 600,489<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 5m to now” at 600,489">

5. after: click at 956,498<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 956,498">

6. after: type “sleep 5m to now” at 600,489<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “sleep 5m to now” at 600,489">

7. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 359,712">

8. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 6.2 s after click at 359,712">

9. 👁 watched, click at 912,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 912,712">

10. after: click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 359,712">

11. after: click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,271">

12. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 227,484">

13. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,484">

14. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 227,484">

15. after: click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,484">

16. after: click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 840,712">

17. after: click at 494,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 494,712">

18. 👁 watched, 4.7 s after click at 359,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.7 s after click at 359,712">

19. 👁 watched, click at 912,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 912,712">

20. after: click at 359,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 359,712">

21. after: click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 840,712">

22. after: click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 950,712">

23. after: click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,484">

24. after: click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
