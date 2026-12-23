# WatchSleep · waking up within a minute cancels the sleep on the watch

✅ **Holds.** Tapping Woke up a few seconds after the start (past the two seconds, Logged closed) opened Logged with "Sleep cancelled" over "Slept &lt;1m", spoken "Slept less than a minute", with Undo and no time to change. Turning the crown while it was open opened nothing: Sleep cancelled was still showing after the turn and a further clock step. Once Logged closed, Main's sleep edge button reads "Start sleep", and the screen reader reads only "Start sleep · button", with no "Awake since" or "Asleep since" state.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: waking up within a minute cancels the sleep on the watch
Given a sleep started a few seconds ago, past the two seconds, its Logged closed
When the parent taps Woke up
Then Logged reads "Sleep cancelled" over how long it lasted in clock minutes: "Slept <1m", spoken "Slept less than a minute", or "Slept 1m" when it crossed a minute's turn (4:20:50 to 4:21:10), with Undo and no time to change
And turning the crown there opens nothing
And once Logged has closed, the sleep edge button reads "Start sleep" with no state, as no sleep is left
```

**Test data**

- a new watch with no feeds, diapers or sleeps
- three sleeps, each started on the watch, its Logged closed with a tap on the background, then ended with Woke up and cancelled: the first for Logged's text and Main after it, the second closed before the crown turn could be checked, the third with the clock stepped at 0.85 s a step for the crown turn

**Steps** (31)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,494">

4. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,494">

5. after: click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,494">

6. 👁 watched, 0.6 s after click at 110,220<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 110,220">

7. 👁 watched, 1.1 s after click at 110,220<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 110,220">

8. 👁 watched, click at 227,480<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 227,480">

9. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,480">

10. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,480">

11. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,480">

12. after: click at 110,220<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 110,220">

13. after: wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 1 s">

14. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 227,494">

15. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 227,494">

16. after: click at 227,494<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,494">

17. 👁 watched, 0.9 s after click at 110,220<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.9 s after click at 110,220">

18. 👁 watched, click at 227,480<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 227,480">

19. after: click at 110,220<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 110,220">

20. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after scroll down at 227,345">

21. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after scroll down at 227,345">

22. 👁 watched, click at 695,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 695,712">

23. after: scroll down at 227,345<br>
   <img src="step-23.png" width="512" alt="step 23: after: scroll down at 227,345">

24. after: click at 227,494<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 227,494">

25. after: click at 825,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 825,712">

26. after: click at 825,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 825,712">

27. after: click at 825,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 825,712">

28. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after scroll down at 227,345">

29. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after scroll down at 227,345">

30. 👁 watched, click at 825,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 825,712">

31. after: scroll down at 227,345<br>
   <img src="step-31.png" width="512" alt="step 31: after: scroll down at 227,345">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="waking up within a minute cancels the sleep on the watch: the final screen">
