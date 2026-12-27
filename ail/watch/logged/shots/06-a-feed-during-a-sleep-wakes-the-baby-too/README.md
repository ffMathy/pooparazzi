# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** With a sleep running since 11:33 PM (Asleep 5m at 11:38), logging a food feed showed Logged reading "Food at 11:38 PM" over "Woke up too". After Logged closed, Main's sleep edge button reads "Start sleep", spoken with the state "Awake since 11:38 PM", the same time as the feed ("Last feed, food, 2 minutes ago, at 11:38 PM").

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

- a sleep started at 11:38 PM with its start moved to 11:33 PM, 5 minutes ago
- a food feed logged on the watch at 11:38 PM during that sleep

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

7. after: click at 841,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 841,712">

8. after: drag from 900,712 to 560,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: drag from 900,712 to 560,712">

9. after: click at 841,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 841,712">

10. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 227,494">

11. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 227,494">

12. 👁 watched, click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 950,712">

13. after: click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,494">

14. after: click at 227,358<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,358">

15. after: click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 155,324">

16. after: click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 950,712">

17. after: click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 950,712">

18. after: click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 950,712">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

20. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 841,712">

21. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 841,712">

22. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.1 s after click at 841,712">

23. 👁 watched, 4.1 s after click at 841,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 4.1 s after click at 841,712">

24. 👁 watched, 5.1 s after click at 841,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 5.1 s after click at 841,712">

25. 👁 watched, 6.1 s after click at 841,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 6.1 s after click at 841,712">

26. 👁 watched, click at 841,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 841,712">

27. 👁 watched, 1.1 s after click at 841,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 841,712">

28. 👁 watched, 2.1 s after click at 841,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 841,712">

29. 👁 watched, 3.1 s after click at 841,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 3.1 s after click at 841,712">

30. 👁 watched, 4.1 s after click at 841,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 4.1 s after click at 841,712">

31. 👁 watched, 5.1 s after click at 841,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 5.1 s after click at 841,712">

32. 👁 watched, 6.1 s after click at 841,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 6.1 s after click at 841,712">

33. 👁 watched, 7.1 s after click at 841,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 7.1 s after click at 841,712">

**The screen it ended on**, after: click at 841,712

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
