# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After logging a food feed during the sleep and tapping Undo on its Logged ("Food at 3:45 AM", "Woke up too"), Main is back at 3:45 with the title "Asleep 5m" (asleep since 3:40 AM), the sleep edge button "Woke up", and the Feed row "No feeds yet".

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
- a sleep started 5 minutes ago (3:40 AM), still running, set with the phone's Logs box "sleep 5m to now" and New: US
- a food feed logged on the watch at 3:45 AM during that sleep, then undone

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: type “sleep 5m to now” at 630,490<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “sleep 5m to now” at 630,490">

4. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3.1 s after click at 359,712">

5. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.2 s after click at 359,712">

6. 👁 watched, click at 912,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 912,712">

7. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 912,712">

8. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 912,712">

9. 👁 watched, click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 227,271">

10. after: click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 359,712">

11. after: click at 227,483<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,483">

12. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 227,508">

13. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 227,508">

14. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 227,508">

15. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 227,508">

16. 👁 watched, 2.6 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.6 s after click at 227,508">

17. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 227,508">

18. after: click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,508">

19. after: click at 494,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 494,712">

20. 👁 watched, 5.1 s after click at 359,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after click at 359,712">

21. 👁 watched, click at 912,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 912,712">

22. 👁 watched, 1.1 s after click at 912,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 912,712">

23. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 912,712">

24. 👁 watched, click at 841,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 841,712">

25. after: click at 359,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 359,712">

26. after: click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 950,712">

27. after: click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 950,712">

28. after: click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 227,508">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
