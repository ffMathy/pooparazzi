# Sleep · a second tap within two seconds changes nothing

✅ **Holds.** Two Woke up taps were made after the receipt closed with Done. The first, in step 35, landed inside the 600 ms guard after Done; the guard ignores such taps without a notice, as the spec says. The second, in step 36, was still within two seconds of the sleep's start. On the screens watched after it, the sleep kept running, the button still read "Woke up", and in place of Today a notice read "Asleep" over "Already asleep since 10:27 PM", the sleep's start. After about 2 s of stepped clock, the screen now shows the notice gone and Today back. The sleep is still running ("Asleep · just now · 10:27 PM"), and the button still reads "Woke up".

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

- a sleep started at 10:27 PM on a fresh US install, its "Sleep started" receipt closed with Done

**Steps** (36)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 159,641">

6. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 159,641">

7. 👁 watched, click at 787,711<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 787,711">

8. after: click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,641">

9. after: click at 917,711<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 917,711">

10. after: click at 917,711<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 917,711">

11. after: click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 233,647">

12. after: click at 159,641<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,641">

13. after: click at 917,711<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 917,711">

14. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 159,641">

15. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 159,641">

16. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 159,641">

17. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 159,641">

18. 👁 watched, 2.6 s after click at 159,641<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.6 s after click at 159,641">

19. 👁 watched, click at 917,711<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 917,711">

20. after: click at 159,641<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 159,641">

21. after: click at 917,711<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 917,711">

22. after: click at 787,711<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 787,711">

23. after: click at 917,711<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 917,711">

24. after: click at 917,711<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 917,711">

25. after: click at 159,641<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 159,641">

26. after: click at 917,711<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 917,711">

27. after: click at 917,711<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 917,711">

28. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 159,641">

29. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 159,641">

30. 👁 watched, click at 159,641<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 159,641">

31. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 159,641">

32. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 159,641">

33. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 159,641">

34. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.1 s after click at 159,641">

35. 👁 watched, 2.6 s after click at 159,641<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.6 s after click at 159,641">

36. 👁 watched, click at 917,711<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 917,711">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
