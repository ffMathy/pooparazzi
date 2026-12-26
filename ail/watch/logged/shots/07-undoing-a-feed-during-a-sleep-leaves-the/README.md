# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After Undo on Logged ("Food at 12:57 AM", "Woke up too"), Main's title reads "Asleep 6m", which is right for a sleep running since 12:51 AM with the watch at 12:57 (setup took it from 5 to 6 clock minutes). The sleep edge button reads "Woke up" (spoken "Asleep since 12:51 AM"), and the Feed row reads "No feeds yet".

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
- a running sleep started 5 minutes before the setup (since 12:51 AM), made with the phone's Logs box "sleep 5m to now" and New: US
- a food feed logged on the watch at 12:57 AM during that sleep, then undone

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: type “sleep 5m to now” at 640,496<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “sleep 5m to now” at 640,496">

4. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 359,712">

5. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 4.1 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 8.1 s after click at 359,712">

8. 👁 watched, click at 912,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 912,712">

9. after: click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 359,712">

10. after: click at 227,271<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,271">

11. after: click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,484">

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

18. 👁 watched, 3.6 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.6 s after click at 227,508">

19. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 227,508">

20. after: click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,508">

21. after: click at 841,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 841,712">

22. after: click at 494,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 494,712">

23. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.6 s after click at 359,712">

24. 👁 watched, 7.1 s after click at 359,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 7.1 s after click at 359,712">

25. after: click at 359,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 359,712">

26. after: click at 912,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 912,712">

27. after: click at 841,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 841,712">

28. after: click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 950,712">

29. after: click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 950,712">

30. after: click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
