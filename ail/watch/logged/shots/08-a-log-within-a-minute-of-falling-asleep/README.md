# WatchLogged · a log within a minute of falling asleep cancels the sleep

✅ **Holds.** Logging a plain diaper seconds after starting a sleep showed Logged with "Diaper at 5:40 AM" (the time now: Main's clock read 5:40 right after) over "Sleep cancelled too". Once Logged closed by itself, Main's sleep edge button read "Start sleep" with no state, on the screen and in the screen reader's list ("Start sleep · button").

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

- a new watch, just installed, with the phone in reach
- a sleep started at 5:40 AM, its Logged left to close by itself
- a plain diaper change (nothing checked) logged at 5:40 AM, within a minute of the sleep's start
- an earlier run of the same sleep and plain diaper at 5:39 AM, repeated because the minute changed during it

**Steps** (36)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 227,494">

4. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 227,494">

5. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 227,494">

6. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 227,494">

7. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 5.1 s after click at 227,494">

8. 👁 watched, click at 227,376<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 227,376">

9. after: click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,494">

10. 👁 watched, 0.8 s after click at 227,496<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.8 s after click at 227,496">

11. 👁 watched, 1.6 s after click at 227,496<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,496">

12. 👁 watched, 2.3 s after click at 227,496<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.3 s after click at 227,496">

13. 👁 watched, 3.1 s after click at 227,496<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 227,496">

14. 👁 watched, 3.8 s after click at 227,496<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.8 s after click at 227,496">

15. 👁 watched, 4.6 s after click at 227,496<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.6 s after click at 227,496">

16. 👁 watched, 5.3 s after click at 227,496<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 5.3 s after click at 227,496">

17. 👁 watched, 6.1 s after click at 227,496<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 6.1 s after click at 227,496">

18. 👁 watched, 6.8 s after click at 227,496<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 6.8 s after click at 227,496">

19. 👁 watched, click at 227,494<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 227,494">

20. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 227,494">

21. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 227,494">

22. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.1 s after click at 227,494">

23. 👁 watched, 4.1 s after click at 227,494<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 4.1 s after click at 227,494">

24. 👁 watched, 5.1 s after click at 227,494<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 5.1 s after click at 227,494">

25. 👁 watched, click at 227,376<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 227,376">

26. after: click at 227,496<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 227,496">

27. 👁 watched, 0.8 s after click at 227,496<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.8 s after click at 227,496">

28. 👁 watched, 1.5 s after click at 227,496<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.5 s after click at 227,496">

29. 👁 watched, 2.2 s after click at 227,496<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.2 s after click at 227,496">

30. 👁 watched, 2.9 s after click at 227,496<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.9 s after click at 227,496">

31. 👁 watched, 3.6 s after click at 227,496<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.6 s after click at 227,496">

32. 👁 watched, 4.3 s after click at 227,496<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 4.3 s after click at 227,496">

33. 👁 watched, 5 s after click at 227,496<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 5 s after click at 227,496">

34. 👁 watched, 5.7 s after click at 227,496<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 5.7 s after click at 227,496">

35. 👁 watched, 6.4 s after click at 227,496<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 6.4 s after click at 227,496">

36. 👁 watched, 7.1 s after click at 227,496<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 7.1 s after click at 227,496">

**The screen it ended on**, after: click at 227,496

<img src="final.png" width="512" alt="a log within a minute of falling asleep cancels the sleep: the final screen">
