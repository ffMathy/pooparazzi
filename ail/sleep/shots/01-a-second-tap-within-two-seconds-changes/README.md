# Sleep · a second tap within two seconds changes nothing

❌ **Does not hold.** After tapping Woke up about 1.2 s after the 7:50 PM sleep started (receipt closed with Done), the sleep keeps running and the button still reads "Woke up". But no notice appeared on any of the 10 screens watched over 3.2 s: the Today card (0 feeds, 0 pee, 0 poop, &lt;1m sleep) stays in place. The screen reader list also has no "Asleep" / "Already asleep since 7:50 PM". The spec says the notice should read "Asleep" over "Already asleep since" the start, in place of Today. An earlier run, with the tap about 0.9 s after Done (past the 600 ms ignore window), showed the same: no notice.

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

- a fresh US install with onboarding skipped, and a sleep started at 7:50 PM and closed with Done on its receipt

**Steps** (51)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 363,712">

5. after: click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,429">

6. after: click at 288,22<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,22">

7. after: click at 787,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 787,712">

8. after: click at 918,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 918,712">

9. after: click at 787,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 787,712">

10. after: click at 918,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 918,712">

11. after: click at 918,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 918,712">

12. after: click at 918,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 918,712">

13. 👁 watched, 0.7 s after click at 159,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.7 s after click at 159,641">

14. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,641">

15. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 159,641">

16. 👁 watched, 2.2 s after click at 159,641<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.2 s after click at 159,641">

17. 👁 watched, 2.7 s after click at 159,641<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.7 s after click at 159,641">

18. 👁 watched, click at 363,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 363,712">

19. after: click at 159,641<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 159,641">

20. after: click at 160,429<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 160,429">

21. after: click at 288,22<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 288,22">

22. after: click at 159,641<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 159,641">

23. after: click at 233,647<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 233,647">

24. after: click at 918,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 918,712">

25. 👁 watched, 0.5 s after click at 159,641<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.5 s after click at 159,641">

26. 👁 watched, 0.7 s after click at 159,641<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.7 s after click at 159,641">

27. 👁 watched, 1 s after click at 159,641<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1 s after click at 159,641">

28. 👁 watched, 1.3 s after click at 159,641<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.3 s after click at 159,641">

29. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 159,641">

30. 👁 watched, 1.9 s after click at 159,641<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.9 s after click at 159,641">

31. 👁 watched, 2.2 s after click at 159,641<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.2 s after click at 159,641">

32. 👁 watched, 2.5 s after click at 159,641<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.5 s after click at 159,641">

33. 👁 watched, 2.8 s after click at 159,641<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.8 s after click at 159,641">

34. 👁 watched, click at 363,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 363,712">

35. after: click at 159,641<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 159,641">

36. after: click at 160,429<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 160,429">

37. after: click at 288,22<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 288,22">

38. after: click at 787,712<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 787,712">

39. after: click at 787,712<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 787,712">

40. after: click at 918,712<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 918,712">

41. after: click at 918,712<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 918,712">

42. 👁 watched, 0.5 s after click at 159,641<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.5 s after click at 159,641">

43. 👁 watched, 0.8 s after click at 159,641<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.8 s after click at 159,641">

44. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 159,641">

45. 👁 watched, 1.4 s after click at 159,641<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.4 s after click at 159,641">

46. 👁 watched, 1.7 s after click at 159,641<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.7 s after click at 159,641">

47. 👁 watched, 2 s after click at 159,641<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 2 s after click at 159,641">

48. 👁 watched, 2.2 s after click at 159,641<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 2.2 s after click at 159,641">

49. 👁 watched, 2.5 s after click at 159,641<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 2.5 s after click at 159,641">

50. 👁 watched, 2.8 s after click at 159,641<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 2.8 s after click at 159,641">

51. 👁 watched, 3.2 s after click at 159,641<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 3.2 s after click at 159,641">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
