# Sleep · a second tap within two seconds changes nothing

✅ **Holds.** Right after Done on a fresh sleep's receipt, tapping Woke up changed nothing: the ring kept showing Asleep since 2:16 PM and the button still read "Woke up". The notice read "Asleep" over "Already asleep since 2:16 PM", matching the sleep's start. About two seconds of phone time later (stepped clock, 0.85 s a step) the notice was gone and Today was back, with the sleep still running (1m, since 2:16 PM).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing
Given a sleep started a second ago, its receipt closed with Done
When the parent taps Woke up
Then the sleep keeps running and the sleep button still reads "Woke up"
And the notice reads "Asleep" over "Already asleep since" the sleep's start
And two seconds later the notice is gone
```

**Test data**

- an earlier sleep started at 2:16 PM and ended at once (receipt "Sleep cancelled"), to clear the notification permission dialog
- a fresh sleep started at 2:16 PM, its receipt closed with Done, still running

**Steps** (39)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. 👁 watched, 0.6 s after click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 288,23">

4. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 288,23">

5. 👁 watched, 1.6 s after click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 288,23">

6. 👁 watched, click at 26,27<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 26,27">

7. after: click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 288,23">

8. after: click at 710,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 710,712">

9. after: wait 1.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1.5 s">

10. after: wait 1.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1.5 s">

11. after: wait 1.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1.5 s">

12. after: wait 1.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1.5 s">

13. after: wait 1.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 1.5 s">

14. after: wait 1.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 1.5 s">

15. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 830,712">

16. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 830,712">

17. 👁 watched, click at 830,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 830,712">

18. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 830,712">

19. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 830,712">

20. 👁 watched, click at 830,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 830,712">

21. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 830,712">

22. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 830,712">

23. 👁 watched, click at 160,641<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 160,641">

24. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 160,641">

25. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 160,641">

26. 👁 watched, click at 233,647<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 233,647">

27. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 233,647">

28. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 233,647">

29. 👁 watched, click at 160,641<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 160,641">

30. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 160,641">

31. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 160,641">

32. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.6 s after click at 160,641">

33. after: click at 830,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 830,712">

34. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 830,712">

35. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 830,712">

36. 👁 watched, click at 830,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 830,712">

37. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 830,712">

38. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 830,712">

39. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.6 s after click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
