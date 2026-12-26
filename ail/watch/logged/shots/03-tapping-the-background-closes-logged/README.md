# WatchLogged · tapping the background closes logged

✅ **Holds.** With Logged for a food feed live (past its first second, plenty of arc left), one tap on the background brought Main back within 0.4 s, well before the five seconds could run out. The Feed row reads "just now" (spoken "Last feed, food, just now, at 6:47 PM") while the clock shows 6:47.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a new watch with no logs, joined to the phone
- a food feed logged on the watch at 6:47 PM

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. 👁 watched, 0.5 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.5 s after click at 227,484">

6. 👁 watched, 0.9 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.9 s after click at 227,484">

7. 👁 watched, 1.3 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 227,484">

8. after: click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,484">

9. after: click at 572,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 572,712">

10. after: click at 227,271<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,271">

11. after: wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1 s">

12. after: click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,484">

13. 👁 watched, 0.6 s after click at 100,250<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 100,250">

14. 👁 watched, click at 572,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 572,712">

15. after: click at 100,250<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 100,250">

16. after: click at 227,271<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,271">

17. after: click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,484">

18. 👁 watched, 0.4 s after click at 130,185<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.4 s after click at 130,185">

19. 👁 watched, 0.7 s after click at 130,185<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.7 s after click at 130,185">

20. 👁 watched, click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 840,712">

21. after: click at 130,185<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 130,185">

22. after: click at 572,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 572,712">

23. after: click at 227,271<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,271">

24. after: wait 1 s<br>
   <img src="step-24.png" width="512" alt="step 24: after: wait 1 s">

25. after: click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,484">

26. 👁 watched, 0.4 s after click at 130,185<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.4 s after click at 130,185">

27. 👁 watched, 0.7 s after click at 130,185<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.7 s after click at 130,185">

28. 👁 watched, 1 s after click at 130,185<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1 s after click at 130,185">

**The screen it ended on**, after: click at 130,185

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
