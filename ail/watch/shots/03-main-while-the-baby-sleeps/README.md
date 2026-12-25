# Watch · main while the baby sleeps

✅ **Holds.** With a sleep running since 2:36 PM, at 2:46 Main's title line read "Asleep 10m", spoken "Asleep, 10 minutes, since 2:36 PM", and the sleep edge button read "Woke up" over the history icon and "10m". When the minute turned to 2:47 the title read "Asleep 11m", spoken "Asleep, 11 minutes, since 2:36 PM", and the button showed "11m". The button is spoken "Woke up, end sleep" with the state "Asleep since 2:36 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main while the baby sleeps
Given a sleep that started 10 minutes ago
When the parent is on Main
Then the title line reads "Asleep" and how long in clock minutes since the start ("Asleep 10m" right then, "Asleep 11m" once the minute turns), spoken "Asleep," that duration ", since" the sleep's start
And the sleep edge button reads "Woke up" over that duration after the history icon, spoken "Woke up, end sleep", in the state "Asleep since" the sleep's start
```

**Test data**

- typed “sleep 9m to now”
- a running sleep started at 2:36 PM, made by starting the phone app new with the log "sleep 9m to now" and synced to the watch, then left to run until it was 10 and 11 minutes old

**Steps** (33)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,494<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,494">

3. after: click at 227,381<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,381">

4. after: click at 75,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 75,712">

5. after: click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 840,712">

6. after: drag from 900,712 to 560,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: drag from 900,712 to 560,712">

7. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,494">

8. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,494">

9. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 227,494">

10. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 227,494">

11. 👁 watched, 2.6 s after click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 227,494">

12. 👁 watched, 3.1 s after click at 227,494<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 227,494">

13. after: click at 227,494<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,494">

14. after: wait 15 s, not the 240 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 15 s, not the 240 s asked for: a wait is at most 15 s, so a longer one takes several">

15. after: click at 494,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 494,712">

16. 👁 watched, 1.1 s after click at 160,182<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 160,182">

17. 👁 watched, 2.1 s after click at 160,182<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 160,182">

18. 👁 watched, type “sleep 9m to now” at 630,489<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, type “sleep 9m to now” at 630,489">

19. after: click at 160,182<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 160,182">

20. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 359,712">

21. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 4.1 s after click at 359,712">

22. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 6.1 s after click at 359,712">

23. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 8.1 s after click at 359,712">

24. 👁 watched, click at 912,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 912,712">

25. 👁 watched, 2.1 s after click at 912,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 912,712">

26. 👁 watched, 4.1 s after click at 912,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 4.1 s after click at 912,712">

27. 👁 watched, wait 15 s<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, wait 15 s">

28. 👁 watched, 3.1 s after wait 15 s<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 3.1 s after wait 15 s">

29. 👁 watched, 6.1 s after wait 15 s<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 6.1 s after wait 15 s">

30. 👁 watched, wait 15 s<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, wait 15 s">

31. 👁 watched, 3.1 s after wait 15 s<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.1 s after wait 15 s">

32. 👁 watched, 6.1 s after wait 15 s<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 6.1 s after wait 15 s">

33. 👁 watched, 9.1 s after wait 15 s<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 9.1 s after wait 15 s">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="main while the baby sleeps: the final screen">
