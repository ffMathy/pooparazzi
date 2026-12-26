# WatchSleep · waking up on the watch

✅ **Holds.** With a sleep running since 10:53 AM and the clock at 11:03, tapping Woke up once showed Logged with "Woke up at 11:03 AM" over "Slept 10m", spoken "Slept 10 minutes", with Undo. Logged has since closed, and the sleep edge button reads "Start sleep", in the state "Awake since 11:03 AM", the time of the tap (the clock shows 11:10 now because it was switched from held to real time afterwards).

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

- a running sleep whose start was moved back from 11:03 AM to 10:53 AM in Time, so it was 10 minutes old at 11:03 AM
- that sleep ended at 11:03 AM with Woke up

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 950,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 950,712">

4. after: click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 155,324">

5. after: click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 155,324">

6. 👁 watched, 0.6 s after click at 228,508<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 228,508">

7. 👁 watched, 1.1 s after click at 228,508<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 228,508">

8. 👁 watched, 1.6 s after click at 228,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 228,508">

9. 👁 watched, click at 228,480<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 228,480">

10. 👁 watched, 0.6 s after click at 228,480<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 228,480">

11. 👁 watched, 1.1 s after click at 228,480<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 228,480">

12. 👁 watched, 1.6 s after click at 228,480<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 228,480">

13. 👁 watched, 2.1 s after click at 228,480<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 228,480">

14. 👁 watched, 2.6 s after click at 228,480<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.6 s after click at 228,480">

15. 👁 watched, click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 950,712">

16. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 950,712">

17. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 950,712">

18. 👁 watched, 3.1 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 950,712">

19. 👁 watched, 4.1 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 950,712">

20. 👁 watched, 5.1 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after click at 950,712">

21. 👁 watched, 6.1 s after click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 6.1 s after click at 950,712">

22. 👁 watched, click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 840,712">

23. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 840,712">

24. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 840,712">

25. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.1 s after click at 840,712">

26. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 4.1 s after click at 840,712">

27. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 5.1 s after click at 840,712">

28. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 6.1 s after click at 840,712">

29. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 7.1 s after click at 840,712">

30. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 228,508

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
