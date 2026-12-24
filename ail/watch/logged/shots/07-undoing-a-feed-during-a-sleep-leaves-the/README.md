# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After Undo on the food feed's Logged ("Food at 5:08 PM" / "Woke up too"), Main is back with the sleep still running: the title reads "Asleep 6m" at 5:09, which is right for the unchanged 5:03 PM start (it read "Asleep 5m" at 5:08, before the clock minute turned), the sleep edge button reads "Woke up", and the Feed row reads "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- a sleep on a fresh watch, its start set to 5:03 PM, 5 minutes before the watch's 5:08 PM
- a food feed logged at 5:08 PM during that sleep, then taken back with Undo

**Steps** (33)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,494">

4. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,494">

5. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,494">

6. after: click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,494">

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 840,712">

9. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 840,712">

10. 👁 watched, click at 155,324<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 155,324">

11. after: click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 840,712">

12. 👁 watched, 0.6 s after click at 228,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 228,508">

13. 👁 watched, 1.1 s after click at 228,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 228,508">

14. 👁 watched, 1.6 s after click at 228,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 228,508">

15. 👁 watched, click at 228,271<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 228,271">

16. 👁 watched, 0.6 s after click at 228,271<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 228,271">

17. 👁 watched, 1.1 s after click at 228,271<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 228,271">

18. 👁 watched, click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 950,712">

19. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 950,712">

20. 👁 watched, click at 155,484<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 155,484">

21. 👁 watched, 0.6 s after click at 155,484<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 155,484">

22. 👁 watched, 1.1 s after click at 155,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 155,484">

23. 👁 watched, click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 950,712">

24. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 950,712">

25. 👁 watched, click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 950,712">

26. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 950,712">

27. 👁 watched, click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 950,712">

28. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 950,712">

29. 👁 watched, click at 228,508<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 228,508">

30. 👁 watched, 0.6 s after click at 228,508<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 228,508">

31. 👁 watched, click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 950,712">

32. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 950,712">

33. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 950,712">

**The screen it ended on**, after: click at 228,508

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
