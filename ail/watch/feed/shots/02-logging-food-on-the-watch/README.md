# WatchFeed · logging food on the watch

✅ **Holds.** After tapping Food, Logged read "Food at 9:11 PM", the time of the Feed tap shown in Feed type's title, with an Undo button. Once Logged closed by itself, Main at 9:14 showed the Feed row as "3m", the clock minutes since 9:11, and the screen reader panel read "Feed. Last feed, food, 3 minutes ago, at 9:11 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging food on the watch
Given Feed type, opened just now
When the parent taps Food
Then Logged reads "Food at" the time of the Feed tap, with Undo
And once Logged has closed, the Feed row reads how long since the feed in clock minutes ("just now" within its minute), spoken "Feed. Last feed, food," that duration ", at" that time
```

**Test data**

- a food feed logged on the watch at 9:11 PM, the time of the Feed tap
- the harness clock switched to real time so Feed type's buttons became enabled

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 75,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 75,712">

3. 👁 watched, 0.4 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.4 s after click at 227,271">

4. 👁 watched, 0.7 s after click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.7 s after click at 227,271">

5. 👁 watched, 1 s after click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1 s after click at 227,271">

6. 👁 watched, click at 841,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 841,712">

7. 👁 watched, 0.6 s after click at 841,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 841,712">

8. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 841,712">

9. 👁 watched, click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 227,484">

10. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,484">

11. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,484">

12. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 227,484">

13. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 227,484">

14. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 227,484">

15. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 227,484">

16. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.6 s after click at 227,484">

17. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 4.1 s after click at 227,484">

18. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.6 s after click at 227,484">

19. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 5.1 s after click at 227,484">

20. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.6 s after click at 227,484">

21. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 6.1 s after click at 227,484">

22. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 6.6 s after click at 227,484">

23. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 7.1 s after click at 227,484">

24. 👁 watched, 7.6 s after click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 7.6 s after click at 227,484">

25. 👁 watched, 8.1 s after click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 8.1 s after click at 227,484">

**The screen it ended on**, after: click at 227,271

<img src="final.png" width="512" alt="logging food on the watch: the final screen">
