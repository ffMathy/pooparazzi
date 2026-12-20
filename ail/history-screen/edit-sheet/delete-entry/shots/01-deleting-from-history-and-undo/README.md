# DeleteEntry · deleting from History, and Undo

❌ **Does not hold.** I logged a sleep yesterday (Sat 19 Dec) from 1:00 PM to 2:00 PM, opened its edit sheet from History and tapped Delete. I did this three times, and each time the app went back to onboarding: "Welcome to Pooparazzi", Page 1 of 6, with Skip and Next, as on the screen now. The scenario says the sheet closes and History stays open with the row gone and the note "Sleep deleted" with Undo. No such note appeared, so Undo could not be tapped and "Sleep · 1h 00m" could not be checked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: deleting from History, and Undo
Given a sleep yesterday from 1:00 PM to 2:00 PM, its edit sheet open from History
When the parent taps Delete
Then the sheet closes, the row is gone, and the note reads "Sleep deleted" with Undo
And tapping Undo lists "Sleep · 1h 00m" again
```

**Test data**

- typed “sleep 1d 13:00 to 1d 14:00”
- a sleep yesterday (Sat 19 Dec) from 1:00 PM to 2:00 PM, logged before starting the app as just installed in the US

**Steps** (39)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 2 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 2 s">

3. after: type “sleep 1d 13:00 to 1d 14:00” at 640,519<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “sleep 1d 13:00 to 1d 14:00” at 640,519">

4. after: click at 364,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 364,712">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: click at 36,78<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 36,78">

8. after: click at 160,298<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,298">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. after: click at 262,59<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 262,59">

11. after: click at 160,429<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,429">

12. after: click at 288,22<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 288,22">

13. after: click at 204,26<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 204,26">

14. after: wait 1.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 1.5 s">

15. after: click at 364,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 364,712">

16. after: click at 204,26<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 204,26">

17. after: click at 36,78<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 36,78">

18. after: click at 160,298<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 160,298">

19. 👁 watched, 0.6 s after click at 262,59<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 262,59">

20. 👁 watched, 1.1 s after click at 262,59<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 262,59">

21. 👁 watched, 1.6 s after click at 262,59<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 262,59">

22. 👁 watched, 2.1 s after click at 262,59<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 262,59">

23. 👁 watched, 2.6 s after click at 262,59<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after click at 262,59">

24. 👁 watched, click at 160,429<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 160,429">

25. after: click at 262,59<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 262,59">

26. after: click at 288,22<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 288,22">

27. after: click at 204,26<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 204,26">

28. after: click at 364,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 364,712">

29. after: click at 204,26<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 204,26">

30. after: click at 36,78<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 36,78">

31. after: click at 160,298<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 160,298">

32. 👁 watched, 0.6 s after click at 262,59<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 262,59">

33. 👁 watched, 1.1 s after click at 262,59<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 262,59">

34. 👁 watched, 1.6 s after click at 262,59<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 262,59">

35. 👁 watched, 2.1 s after click at 262,59<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after click at 262,59">

36. 👁 watched, 2.6 s after click at 262,59<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.6 s after click at 262,59">

37. 👁 watched, 3.1 s after click at 262,59<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 3.1 s after click at 262,59">

38. 👁 watched, 3.6 s after click at 262,59<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.6 s after click at 262,59">

39. 👁 watched, click at 160,429<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 160,429">

**The screen it ended on**, after: click at 262,59

<img src="final.png" width="512" alt="deleting from History, and Undo: the final screen">
