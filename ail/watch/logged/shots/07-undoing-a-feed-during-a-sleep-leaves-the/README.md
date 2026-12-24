# WatchLogged · undoing a feed during a sleep leaves the sleep running

✅ **Holds.** After Undo on the feed's Logged ("Food at 12:16 AM", "Woke up too"), Main's title reads "Asleep 6m" at 12:17 for the sleep since 12:11 AM, which is the right time since its start (it read "Asleep 5m" at 12:16, just before the feed; the minute turned while undoing). The sleep edge button reads "Woke up" and the Feed row reads "No feeds yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- a new watch with no feeds or diapers logged
- a running sleep started at 12:11 AM, its start moved back 5 minutes on Time from 12:16 AM
- a food feed logged at 12:16 AM during the sleep, then undone

**Steps** (38)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 240,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 240,382">

5. after: click at 76,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 76,712">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. after: drag from 900,712 to 520,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: drag from 900,712 to 520,712">

8. after: click at 912,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 912,712">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. after: click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 840,712">

11. after: wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several">

12. after: wait 15 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 15 s">

13. after: wait 15 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 15 s">

14. after: wait 15 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 15 s">

15. after: wait 15 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 15 s">

16. after: click at 227,271<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,271">

17. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.5 s after click at 227,484">

18. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.9 s after click at 227,484">

19. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.3 s after click at 227,484">

20. after: click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,484">

21. 👁 watched, 0.6 s after click at 240,515<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 240,515">

22. 👁 watched, 1.1 s after click at 240,515<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 240,515">

23. 👁 watched, 1.6 s after click at 240,515<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 240,515">

24. 👁 watched, 2.1 s after click at 240,515<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 240,515">

25. 👁 watched, 2.6 s after click at 240,515<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.6 s after click at 240,515">

26. 👁 watched, 3.1 s after click at 240,515<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 240,515">

27. after: click at 240,515<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 240,515">

28. after: click at 572,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 572,712">

29. after: click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 840,712">

30. after: click at 227,494<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 227,494">

31. after: click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 950,712">

32. after: click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 950,712">

33. after: click at 155,324<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 155,324">

34. after: click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 227,508">

35. after: click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 950,712">

36. after: click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 950,712">

37. after: click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 950,712">

38. after: click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
