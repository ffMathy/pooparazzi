# WatchSleep · a second tap within two seconds changes nothing on the watch

✅ **Holds.** Tapping Woke up about 1 s after the sleep started (Logged closed with a background tap) made the sleep edge button read "Already" over "asleep", spoken "Already asleep", while the title stayed "Asleep &lt;1m". About two seconds later the button reads "Woke up" again, in the state "Asleep since 3:49 AM", and the title still says "Asleep &lt;1m", so the sleep keeps running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing on the watch
Given a sleep started a second ago, its Logged closed with a tap on the background
When the parent taps Woke up
Then the sleep edge button reads "Already" over "asleep", spoken "Already asleep", and the sleep keeps running
And two seconds later it reads "Woke up" again
```

**Test data**

- a sleep started on the watch at 3:49 AM, about a second before the tap on Woke up, its Logged closed with a tap on the background
- earlier sleeps at 3:49 AM ended within a minute ("Sleep cancelled") while setting up
- the test clock set to 0.3 s a step

**Steps** (37)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 841,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 841,712">

3. 👁 watched, 0.6 s after wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after wait 1 s">

4. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after wait 1 s">

5. 👁 watched, 1.6 s after wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after wait 1 s">

6. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after wait 1 s">

7. 👁 watched, 2.6 s after wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.6 s after wait 1 s">

8. 👁 watched, click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 950,712">

9. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 950,712">

10. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 950,712">

11. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 950,712">

12. 👁 watched, click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 950,712">

13. after: wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 1 s">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 370,250<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 370,250">

16. after: click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 950,712">

17. after: click at 370,250<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 370,250">

18. after: click at 80,205<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 80,205">

19. after: wait 0.1 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 0.1 s">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. 👁 watched, 0.4 s after click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.4 s after click at 950,712">

22. 👁 watched, 0.7 s after click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.7 s after click at 950,712">

23. 👁 watched, 1 s after click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1 s after click at 950,712">

24. 👁 watched, 1.3 s after click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.3 s after click at 950,712">

25. 👁 watched, click at 841,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 841,712">

26. after: click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 950,712">

27. after: click at 370,250<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 370,250">

28. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 950,712">

29. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 950,712">

30. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.6 s after click at 950,712">

31. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after click at 950,712">

32. 👁 watched, 2.6 s after click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.6 s after click at 950,712">

33. 👁 watched, click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 950,712">

34. after: click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 950,712">

35. after: click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 950,712">

36. after: click at 370,250<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 370,250">

37. after: click at 227,480<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 227,480">

**The screen it ended on**, after: double-click at 950,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing on the watch: the final screen">
