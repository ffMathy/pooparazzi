# WatchLogged · tapping the background closes logged

✅ **Holds.** With Logged ("Food at 12:46 AM") past its first second (Dismiss and Undo enabled, bezel arc still mostly full), tapping the background at the top closed it. Main is back with the title 12:46, and the Feed row reads "just now" (spoken "Feed. Last feed, food, just now, at 12:46 AM"), above "No diapers yet" and "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a new watch with no earlier logs
- a food feed logged on the watch at 12:46 AM

**Steps** (26)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,484">

5. 👁 watched, 0.6 s after click at 340,235<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 340,235">

6. 👁 watched, 1.1 s after click at 340,235<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 340,235">

7. 👁 watched, 1.6 s after click at 340,235<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 340,235">

8. after: click at 340,235<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 340,235">

9. after: click at 75,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 75,712">

10. after: click at 572,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 572,712">

11. after: click at 227,271<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,271">

12. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.5 s after click at 227,484">

13. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.9 s after click at 227,484">

14. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.3 s after click at 227,484">

15. after: click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 227,484">

16. after: click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 840,712">

17. after: click at 572,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 572,712">

18. after: click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 840,712">

19. after: click at 227,271<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 227,271">

20. after: click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,484">

21. after: click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 950,712">

22. 👁 watched, 0.4 s after click at 227,150<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.4 s after click at 227,150">

23. 👁 watched, 0.7 s after click at 227,150<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.7 s after click at 227,150">

24. 👁 watched, 1 s after click at 227,150<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1 s after click at 227,150">

25. 👁 watched, 1.3 s after click at 227,150<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.3 s after click at 227,150">

26. 👁 watched, 1.6 s after click at 227,150<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 227,150">

**The screen it ended on**, after: click at 227,150

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
