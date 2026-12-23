# WatchLogged · a log within a minute of falling asleep cancels the sleep

✅ **Holds.** With a sleep started seconds earlier and its Logged closed, logging a plain diaper showed Logged reading "Diaper at 8:41 PM" (the time now, 8:41) over "Sleep cancelled too". Once Logged closed by itself, Main's sleep edge button reads "Start sleep" with no state, and the screen reader says only "Start sleep · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a log within a minute of falling asleep cancels the sleep
Given a sleep started a few seconds ago, its Logged closed
When the parent logs a plain diaper change
Then Logged reads "Diaper at" the time now over "Sleep cancelled too"
And once Logged has closed, the sleep edge button reads "Start sleep" with no state
```

**Test data**

- a new watch with no earlier logs
- a sleep started on the watch a few seconds before the diaper
- a plain diaper change logged on the watch at 8:41 PM

**Steps** (32)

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

6. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 227,494">

7. 👁 watched, 2.6 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.6 s after click at 227,494">

8. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 227,494">

9. 👁 watched, 3.6 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.6 s after click at 227,494">

10. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.1 s after click at 227,494">

11. 👁 watched, 4.6 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.6 s after click at 227,494">

12. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 5.1 s after click at 227,494">

13. 👁 watched, 5.6 s after click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 5.6 s after click at 227,494">

14. 👁 watched, 6.1 s after click at 227,494<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 6.1 s after click at 227,494">

15. 👁 watched, click at 227,376<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 227,376">

16. after: click at 227,494<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,494">

17. 👁 watched, 0.6 s after click at 227,496<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 227,496">

18. 👁 watched, 1.1 s after click at 227,496<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 227,496">

19. 👁 watched, 1.6 s after click at 227,496<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 227,496">

20. 👁 watched, 2.1 s after click at 227,496<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 227,496">

21. 👁 watched, 2.6 s after click at 227,496<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.6 s after click at 227,496">

22. 👁 watched, 3.1 s after click at 227,496<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.1 s after click at 227,496">

23. 👁 watched, 3.6 s after click at 227,496<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.6 s after click at 227,496">

24. 👁 watched, 4.1 s after click at 227,496<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 4.1 s after click at 227,496">

25. 👁 watched, 4.6 s after click at 227,496<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 4.6 s after click at 227,496">

26. 👁 watched, 5.1 s after click at 227,496<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 5.1 s after click at 227,496">

27. 👁 watched, 5.6 s after click at 227,496<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 5.6 s after click at 227,496">

28. 👁 watched, 6.1 s after click at 227,496<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 6.1 s after click at 227,496">

29. 👁 watched, 6.6 s after click at 227,496<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 6.6 s after click at 227,496">

30. 👁 watched, 7.1 s after click at 227,496<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 7.1 s after click at 227,496">

31. 👁 watched, 7.6 s after click at 227,496<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 7.6 s after click at 227,496">

32. 👁 watched, 8.1 s after click at 227,496<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 8.1 s after click at 227,496">

**The screen it ended on**, after: click at 227,496

<img src="final.png" width="512" alt="a log within a minute of falling asleep cancels the sleep: the final screen">
