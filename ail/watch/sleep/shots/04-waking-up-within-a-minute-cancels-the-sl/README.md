# WatchSleep · waking up within a minute cancels the sleep on the watch

✅ **Holds.** After one tap on Woke up within a minute of the start, Logged read "Sleep cancelled" over "Slept &lt;1m" (spoken "Slept less than a minute") with Undo and no time to change; an earlier run that crossed a minute's turn (12:05 to 12:06) read "Slept 1m". Turning the crown twice while Logged was open opened nothing. Once Logged had closed, the sleep edge button reads "Start sleep" and the screen reader reads only "Start sleep · button", with no Awake since or Asleep since state.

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

- a fresh watch (New watch) with no earlier sleep
- a first sleep started at 12:05 PM and cancelled at 12:06 PM, across a minute's turn (Slept 1m)
- a second sleep started at 12:06 PM with the clock at 0.85 s a step, its Logged closed, cancelled a few seconds later (Slept &lt;1m)

**Steps** (36)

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

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: click at 227,480<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,480">

9. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after scroll down at 227,345">

10. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after scroll down at 227,345">

11. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after scroll down at 227,345">

12. 👁 watched, 2.1 s after scroll down at 227,345<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after scroll down at 227,345">

13. 👁 watched, 2.6 s after scroll down at 227,345<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.6 s after scroll down at 227,345">

14. 👁 watched, 3.1 s after scroll down at 227,345<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after scroll down at 227,345">

15. 👁 watched, 3.6 s after scroll down at 227,345<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.6 s after scroll down at 227,345">

16. 👁 watched, 4.1 s after scroll down at 227,345<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 4.1 s after scroll down at 227,345">

17. 👁 watched, 4.6 s after scroll down at 227,345<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 4.6 s after scroll down at 227,345">

18. 👁 watched, 5.1 s after scroll down at 227,345<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 5.1 s after scroll down at 227,345">

19. 👁 watched, 5.6 s after scroll down at 227,345<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 5.6 s after scroll down at 227,345">

20. 👁 watched, 6.1 s after scroll down at 227,345<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 6.1 s after scroll down at 227,345">

21. 👁 watched, 6.6 s after scroll down at 227,345<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 6.6 s after scroll down at 227,345">

22. 👁 watched, click at 841,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 841,712">

23. after: scroll down at 227,345<br>
   <img src="step-23.png" width="512" alt="step 23: after: scroll down at 227,345">

24. after: wait 0.5 s<br>
   <img src="step-24.png" width="512" alt="step 24: after: wait 0.5 s">

25. after: wait 0.3 s<br>
   <img src="step-25.png" width="512" alt="step 25: after: wait 0.3 s">

26. after: wait 0.3 s<br>
   <img src="step-26.png" width="512" alt="step 26: after: wait 0.3 s">

27. after: wait 0.3 s<br>
   <img src="step-27.png" width="512" alt="step 27: after: wait 0.3 s">

28. after: scroll down at 227,345<br>
   <img src="step-28.png" width="512" alt="step 28: after: scroll down at 227,345">

29. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after wait 1 s">

30. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after wait 1 s">

31. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.1 s after wait 1 s">

32. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 4.1 s after wait 1 s">

33. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 5.1 s after wait 1 s">

34. 👁 watched, 6.1 s after wait 1 s<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 6.1 s after wait 1 s">

35. 👁 watched, 7.1 s after wait 1 s<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 7.1 s after wait 1 s">

36. 👁 watched, 8.1 s after wait 1 s<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 8.1 s after wait 1 s">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="waking up within a minute cancels the sleep on the watch: the final screen">
