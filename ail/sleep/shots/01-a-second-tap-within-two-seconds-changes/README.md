# Sleep · a second tap within two seconds changes nothing

✅ **Holds.** I tapped Woke up about 1.5 s after the sleep started, about 0.6 s after closing its receipt with Done. Right after the tap the button still read "Woke up", and the notice in place of Today read "Asleep" over "Already asleep since 9:42 PM", the sleep's start (seen on the screens watched at step 41). After about 2 s of phone time on the stepped clock, the notice is gone and Today shows again. The sleep is still running ("Asleep · just now · 9:42 PM") and the button still reads "Woke up".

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

- a sleep started at 9:42 PM on the US phone, its receipt closed with Done

**Steps** (38)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,429">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: click at 787,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 787,712">

5. after: click at 917,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 917,712">

6. after: click at 265,540<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 265,540">

7. after: click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,641">

8. after: click at 264,441<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 264,441">

9. after: click at 265,441<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 265,441">

10. after: click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,641">

11. after: click at 26,26<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 26,26">

12. after: click at 917,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 917,712">

13. after: click at 265,540<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 265,540">

14. after: click at 159,641<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,641">

15. after: click at 264,441<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 264,441">

16. after: click at 264,441<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 264,441">

17. after: click at 159,641<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 159,641">

18. after: click at 175,711<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 175,711">

19. after: click at 917,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 917,712">

20. after: click at 233,647<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 233,647">

21. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 159,641">

22. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 159,641">

23. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 159,641">

24. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 159,641">

25. 👁 watched, 2.6 s after click at 159,641<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.6 s after click at 159,641">

26. 👁 watched, click at 233,647<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 233,647">

27. after: click at 159,641<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 159,641">

28. after: click at 787,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 787,712">

29. after: click at 263,539<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 263,539">

30. after: click at 264,441<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 264,441">

31. after: click at 917,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 917,712">

32. after: click at 233,647<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 233,647">

33. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 159,641">

34. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 159,641">

35. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 159,641">

36. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.1 s after click at 159,641">

37. 👁 watched, 2.6 s after click at 159,641<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.6 s after click at 159,641">

38. 👁 watched, click at 917,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 917,712">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
