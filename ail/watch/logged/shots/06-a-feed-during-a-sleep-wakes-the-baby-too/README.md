# WatchLogged · a feed during a sleep wakes the baby too

✅ **Holds.** With the sleep at 'Asleep 5m', logging a food feed at 11:45 PM showed Logged reading "Food at 11:45 PM" over "Woke up too". After Logged closed by itself, Main's sleep edge button reads "Start sleep" and is spoken "Start sleep · Awake since 11:45 PM", the same time as the feed ("Last feed, food, just now, at 11:45 PM").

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

- a sleep started on the watch at 11:40 PM, left running in real time until Main read 'Asleep 5m'
- a food feed logged on the watch at 11:45 PM during that sleep

**Steps** (36)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 841,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 841,712">

5. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 950,712">

6. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 950,712">

7. 👁 watched, click at 841,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 841,712">

8. after: click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 950,712">

9. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 950,712">

10. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 950,712">

11. 👁 watched, click at 572,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 572,712">

12. after: click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 950,712">

13. after: click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,494">

14. after: click at 248,382<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 248,382">

15. after: click at 75,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 75,712">

16. after: wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several">

17. after: wait 15 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 15 s">

18. after: wait 15 s<br>
   <img src="step-18.png" width="512" alt="step 18: after: wait 15 s">

19. after: wait 15 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 15 s">

20. after: wait 15 s<br>
   <img src="step-20.png" width="512" alt="step 20: after: wait 15 s">

21. after: click at 227,270<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,270">

22. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 227,484">

23. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 227,484">

24. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 227,484">

25. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 227,484">

26. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.6 s after click at 227,484">

27. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 3.1 s after click at 227,484">

28. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 3.6 s after click at 227,484">

29. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 4.1 s after click at 227,484">

30. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 4.6 s after click at 227,484">

31. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 5.1 s after click at 227,484">

32. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 5.6 s after click at 227,484">

33. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 6.1 s after click at 227,484">

34. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 6.6 s after click at 227,484">

35. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 7.1 s after click at 227,484">

36. 👁 watched, 7.6 s after click at 227,484<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 7.6 s after click at 227,484">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
