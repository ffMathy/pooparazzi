# WatchSleep · waking up on the watch

✅ **Holds.** With a sleep running since 2:59 PM and the clock at 3:09, one tap on Woke up showed Logged with "Woke up at 3:09 PM" over "Slept 10m", spoken "Slept 10 minutes", with Undo (seen on the earlier watched screens). Now that Logged has closed, the sleep edge button reads "Start sleep" and the screen reader reads "Start sleep · Awake since 3:09 PM · button", with the watch's clock at 3:09. Outside this scenario: the button also shows a history icon with "7m", which matches neither the 10m sleep nor being awake since 3:09 at 3:09, so it may be worth a look.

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

- a running sleep with its start moved back from 3:09 PM to 2:59 PM through Time (-5m twice, then Done), ended at 3:09 PM with one tap on Woke up

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: click at 950,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 950,712">

4. after: click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 155,324">

5. after: click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 155,324">

6. after: click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,508">

7. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,480">

8. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,480">

9. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 227,480">

10. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 227,480">

11. 👁 watched, 2.6 s after click at 227,480<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 227,480">

12. 👁 watched, click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 950,712">

13. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 950,712">

14. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 950,712">

15. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 950,712">

16. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 950,712">

17. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 950,712">

18. 👁 watched, click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 950,712">

19. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 950,712">

20. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 950,712">

21. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 950,712">

22. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 950,712">

23. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after click at 950,712">

24. 👁 watched, click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 840,712">

25. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 840,712">

26. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 840,712">

27. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 3.1 s after click at 840,712">

28. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 4.1 s after click at 840,712">

29. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 5.1 s after click at 840,712">

30. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 6.1 s after click at 840,712">

**The screen it ended on**, after: click at 227,480

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
