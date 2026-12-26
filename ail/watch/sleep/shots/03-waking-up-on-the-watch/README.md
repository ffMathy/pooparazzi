# WatchSleep · waking up on the watch

✅ **Holds.** With the watch at 12:40 and the sleep running 10m since 12:30 AM, one tap on Woke up showed Logged with "Woke up at 12:40 AM" over "Slept 10m", read by the screen reader as "Slept 10 minutes", with an Undo button. After Logged closed by itself, the sleep edge button reads "Start sleep" and the screen reader gives "Start sleep · Awake since 12:40 AM · button", with the clock at 12:40.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: waking up on the watch
Given a sleep that started 10 minutes ago
When the parent taps Woke up
Then Logged reads "Woke up at" the time now over "Slept 10m", spoken "Slept 10 minutes", with Undo
And once Logged has closed, the sleep edge button reads "Start sleep", in the state "Awake since" the time now
```

**Test data**

- a sleep started at 12:30 AM, left running for 10 minutes with the clock on real time, then ended on the watch at 12:40 AM

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: drag from 840,712 to 500,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: drag from 840,712 to 500,712">

3. after: click at 912,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 912,712">

4. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 952,712">

5. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 952,712">

6. 👁 watched, drag from 900,712 to 500,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, drag from 900,712 to 500,712">

7. after: click at 952,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 952,712">

8. after: click at 912,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 912,712">

9. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 952,712">

10. 👁 watched, 4.1 s after click at 952,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.1 s after click at 952,712">

11. 👁 watched, 6.1 s after click at 952,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 6.1 s after click at 952,712">

12. 👁 watched, 8.1 s after click at 952,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 8.1 s after click at 952,712">

13. 👁 watched, click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 840,712">

14. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 840,712">

15. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 840,712">

16. 👁 watched, wait 15 s, not the 240 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, wait 15 s, not the 240 s asked for: a wait is at most 15 s, so a longer one takes several">

17. after: click at 952,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 952,712">

18. after: wait 15 s<br>
   <img src="step-18.png" width="512" alt="step 18: after: wait 15 s">

19. after: wait 15 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 15 s">

20. after: wait 15 s<br>
   <img src="step-20.png" width="512" alt="step 20: after: wait 15 s">

21. after: wait 15 s<br>
   <img src="step-21.png" width="512" alt="step 21: after: wait 15 s">

22. 👁 watched, 1.1 s after click at 227,490<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 227,490">

23. 👁 watched, 2.1 s after click at 227,490<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 227,490">

24. 👁 watched, 3.1 s after click at 227,490<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 227,490">

25. 👁 watched, 4.1 s after click at 227,490<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 4.1 s after click at 227,490">

26. 👁 watched, 5.1 s after click at 227,490<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 5.1 s after click at 227,490">

27. 👁 watched, 6.1 s after click at 227,490<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 6.1 s after click at 227,490">

28. 👁 watched, 7.1 s after click at 227,490<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 7.1 s after click at 227,490">

29. 👁 watched, 8.1 s after click at 227,490<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 8.1 s after click at 227,490">

30. 👁 watched, 9.1 s after click at 227,490<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 9.1 s after click at 227,490">

**The screen it ended on**, after: click at 227,490

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
