# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** With the sleep reading Asleep 5m, logging a food feed at 6:57 PM showed Logged with "Food at 6:57 PM" over "Woke up too". When Logged closed by itself, Main's sleep edge button read "Start sleep", with the spoken state "Awake since 6:57 PM", the feed's time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed during a sleep wakes the baby too
Given a sleep that started 5 minutes ago
When the parent logs a food feed and Logged closes
Then Logged read "Food at" the time now over "Woke up too"
And Main's sleep edge button reads "Start sleep", in the state "Awake since" the feed's time
```

**Test data**

- a sleep started on the watch at 6:52 PM, left running until Asleep 5m
- a food feed logged on the watch at 6:57 PM during that sleep

**Steps** (32)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. after: drag from 900,712 to 560,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: drag from 900,712 to 560,712">

6. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 227,494">

7. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 227,494">

8. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 227,494">

9. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 4.1 s after click at 227,494">

10. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 5.1 s after click at 227,494">

11. 👁 watched, 6.1 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 6.1 s after click at 227,494">

12. 👁 watched, wait 15 s, not the 240 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, wait 15 s, not the 240 s asked for: a wait is at most 15 s, so a longer one takes several">

13. after: click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,494">

14. after: wait 15 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 15 s">

15. after: wait 15 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 15 s">

16. after: wait 15 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 15 s">

17. after: wait 15 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 15 s">

18. after: click at 227,270<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,270">

19. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 227,484">

20. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 227,484">

21. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 227,484">

22. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 227,484">

23. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after click at 227,484">

24. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 3.1 s after click at 227,484">

25. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.6 s after click at 227,484">

26. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 4.1 s after click at 227,484">

27. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 4.6 s after click at 227,484">

28. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 5.1 s after click at 227,484">

29. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 5.6 s after click at 227,484">

30. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 6.1 s after click at 227,484">

31. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 6.6 s after click at 227,484">

32. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 7.1 s after click at 227,484">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
