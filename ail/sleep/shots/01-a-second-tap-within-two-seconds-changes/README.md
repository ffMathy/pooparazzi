# Sleep · a second tap within two seconds changes nothing

❌ **Does not hold.** A sleep was started at 1:54 PM and its receipt was closed with Done. Tapping Woke up again within two seconds left the sleep running: the ring still says "Asleep · just now" and the button still reads "Woke up". But the notice shown in place of Today reads "Awake" over "Already awake since 1:54 PM". The spec says it should read "Asleep" over "Already asleep since" the sleep's start (guard.asleep), not the awake guard. The notice was gone 0.8 s into the watch, with Today back.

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

- a sleep started at 1:54 PM and still running, on a freshly installed app (US)

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: wait 2 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 2 s">

5. after: click at 787,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 787,712">

6. after: click at 918,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 918,712">

7. after: click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,647">

8. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 159,641">

9. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 159,641">

10. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 159,641">

11. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 159,641">

12. 👁 watched, 2.6 s after click at 159,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.6 s after click at 159,641">

13. 👁 watched, click at 918,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 918,712">

14. after: click at 159,641<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,641">

15. after: click at 787,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 787,712">

16. 👁 watched, 0.4 s after click at 159,641<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.4 s after click at 159,641">

17. 👁 watched, 0.7 s after click at 159,641<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.7 s after click at 159,641">

18. 👁 watched, 1 s after click at 159,641<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1 s after click at 159,641">

19. 👁 watched, 1.3 s after click at 159,641<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.3 s after click at 159,641">

20. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 159,641">

21. 👁 watched, 1.9 s after click at 159,641<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.9 s after click at 159,641">

22. 👁 watched, 2.2 s after click at 159,641<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.2 s after click at 159,641">

23. 👁 watched, 2.5 s after click at 159,641<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.5 s after click at 159,641">

24. 👁 watched, 2.8 s after click at 159,641<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.8 s after click at 159,641">

25. 👁 watched, click at 918,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 918,712">

26. after: click at 159,641<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 159,641">

27. after: click at 918,712<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 918,712">

28. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 159,641">

29. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 159,641">

30. 👁 watched, click at 233,684<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 233,684">

31. after: click at 159,641<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 159,641">

32. after: click at 233,647<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 233,647">

33. 👁 watched, 0.5 s after click at 159,641<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.5 s after click at 159,641">

34. 👁 watched, 0.8 s after click at 159,641<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.8 s after click at 159,641">

35. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 159,641">

36. 👁 watched, 1.4 s after click at 159,641<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.4 s after click at 159,641">

37. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after click at 159,641">

38. 👁 watched, 2 s after click at 159,641<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2 s after click at 159,641">

39. 👁 watched, 2.2 s after click at 159,641<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.2 s after click at 159,641">

40. 👁 watched, 2.6 s after click at 159,641<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.6 s after click at 159,641">

41. 👁 watched, 2.9 s after click at 159,641<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.9 s after click at 159,641">

42. 👁 watched, 3.2 s after click at 159,641<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 3.2 s after click at 159,641">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
