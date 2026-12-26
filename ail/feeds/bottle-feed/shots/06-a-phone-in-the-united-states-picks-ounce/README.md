# BottleFeed · a phone in the United States picks ounces

❌ **Does not hold.** The app never drew its screen, so the Bottle step could not be reached and the amount was never seen. The phone stayed black after New: US (three times, with waits of about 20 s or more), after New: UK, after tapping Feed on the home screen widget, and after opening Pooparazzi from its icon. The phone's home screen itself did draw. The screen reader panel still says only "(a fresh install: the app starts again)". The spec says the amount reads "4 fl oz" after 8 steps and "10 fl oz" at the slider's end; neither the slider nor any amount was ever shown. This may be a fault in the app or in the phone it runs on here; the ounce steps themselves remain untested.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a phone in the United States picks ounces
Given a phone in the United States, and the Bottle step
When the parent slides the amount 8 steps
Then the amount reads "4 fl oz", and at the slider's end "10 fl oz"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (35)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 359,712">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, wait 8 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 8 s">

8. 👁 watched, 3.1 s after wait 8 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after wait 8 s">

9. 👁 watched, click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 160,712">

10. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 160,712">

11. 👁 watched, 4.1 s after click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.1 s after click at 160,712">

12. 👁 watched, click at 66,163<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 66,163">

13. 👁 watched, 2.1 s after click at 66,163<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 66,163">

14. 👁 watched, wait 3 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, wait 3 s">

15. 👁 watched, 2.1 s after wait 3 s<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after wait 3 s">

16. 👁 watched, 4.1 s after wait 3 s<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 4.1 s after wait 3 s">

17. 👁 watched, click at 160,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 160,712">

18. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 160,712">

19. 👁 watched, 4.1 s after click at 160,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 160,712">

20. 👁 watched, click at 102,390<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 102,390">

21. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 102,390">

22. 👁 watched, 4.1 s after click at 102,390<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 4.1 s after click at 102,390">

23. 👁 watched, 6.1 s after click at 102,390<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 6.1 s after click at 102,390">

24. 👁 watched, wait 10 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, wait 10 s">

25. 👁 watched, 3.1 s after wait 10 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.1 s after wait 10 s">

26. 👁 watched, 6.1 s after wait 10 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 6.1 s after wait 10 s">

27. 👁 watched, click at 411,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 411,712">

28. 👁 watched, 5.1 s after click at 411,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 5.1 s after click at 411,712">

29. 👁 watched, wait 8 s<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, wait 8 s">

30. 👁 watched, 3.1 s after wait 8 s<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.1 s after wait 8 s">

31. 👁 watched, click at 359,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 359,712">

32. 👁 watched, 5.1 s after click at 359,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 5.1 s after click at 359,712">

33. 👁 watched, wait 10 s<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, wait 10 s">

34. 👁 watched, 5.1 s after wait 10 s<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 5.1 s after wait 10 s">

35. 👁 watched, 10.1 s after wait 10 s<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 10.1 s after wait 10 s">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a phone in the United States picks ounces: the final screen">
