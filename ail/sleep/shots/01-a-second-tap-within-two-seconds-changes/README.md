# Sleep · a second tap within two seconds changes nothing

❌ **Does not hold.** I started a sleep, closed its receipt with one Done, then tapped Woke up once, two actions (about 1.7 s on the phone's clock at 0.85 s per action) after the start. For about a second Home showed the "Woke up" button and "Today", with no notice. Then the sleep ended: a "Sleep cancelled · Slept &lt;1m" receipt came up, and Home behind it reads "Awake", with the reader now saying "Start sleep · Awake since 1:10 PM". The scenario says the sleep keeps running, the button still reads "Woke up", and a notice "Asleep" over "Already asleep since" the start takes Today's place. No such notice appeared on any screen. Earlier tries that ended the same way came more than 2 s after the start, so only this try counts.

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

- a sleep started on Home with Start sleep at 1:11 PM (US phone, lit clock at 0.85 s per action), its receipt closed with Done

**Steps** (49)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: wait 2 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 2 s">

5. after: click at 776,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 776,711">

6. after: click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,641">

7. after: click at 265,540<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 265,540">

8. after: click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,641">

9. after: click at 264,441<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 264,441">

10. after: click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,641">

11. after: click at 26,26<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 26,26">

12. after: click at 159,641<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,641">

13. after: click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 233,647">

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

19. 👁 watched, click at 233,647<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 233,647">

20. after: click at 159,641<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 159,641">

21. after: click at 159,641<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 159,641">

22. after: click at 233,647<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 233,647">

23. 👁 watched, 0.5 s after click at 159,641<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.5 s after click at 159,641">

24. 👁 watched, 0.9 s after click at 159,641<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.9 s after click at 159,641">

25. 👁 watched, 1.3 s after click at 159,641<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.3 s after click at 159,641">

26. 👁 watched, 1.7 s after click at 159,641<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.7 s after click at 159,641">

27. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 159,641">

28. 👁 watched, 2.5 s after click at 159,641<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.5 s after click at 159,641">

29. 👁 watched, click at 233,647<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 233,647">

30. after: click at 159,641<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 159,641">

31. after: click at 159,641<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 159,641">

32. after: click at 233,647<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 233,647">

33. 👁 watched, 0.5 s after click at 159,641<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.5 s after click at 159,641">

34. 👁 watched, 0.9 s after click at 159,641<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.9 s after click at 159,641">

35. 👁 watched, 1.3 s after click at 159,641<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.3 s after click at 159,641">

36. 👁 watched, 1.7 s after click at 159,641<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.7 s after click at 159,641">

37. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 159,641">

38. 👁 watched, 2.5 s after click at 159,641<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.5 s after click at 159,641">

39. 👁 watched, click at 233,647<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 233,647">

40. after: click at 159,641<br>
   <img src="step-40.png" width="512" alt="step 40: after: click at 159,641">

41. after: click at 159,641<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 159,641">

42. after: click at 776,711<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 776,711">

43. after: click at 776,711<br>
   <img src="step-43.png" width="512" alt="step 43: after: click at 776,711">

44. after: click at 159,641<br>
   <img src="step-44.png" width="512" alt="step 44: after: click at 159,641">

45. after: click at 233,647<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 233,647">

46. after: click at 159,641<br>
   <img src="step-46.png" width="512" alt="step 46: after: click at 159,641">

47. 👁 watched, 0.5 s after click at 233,647<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.5 s after click at 233,647">

48. 👁 watched, 0.9 s after click at 233,647<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.9 s after click at 233,647">

49. 👁 watched, 1.3 s after click at 233,647<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.3 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
