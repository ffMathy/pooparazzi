# BottleFeed · tapping the picked contents again clears it

❌ **Does not hold.** The app never shows its screen, so the Bottle step could not be reached and Formula could not be picked or tapped again. After New: UK (twice), New: US, the Pooparazzi icon on the Home screen (twice) and Feed on the widget, the phone stayed entirely black and the screen reader list stayed empty, though the phone's Home screen itself does appear. The scenario says that tapping Formula again leaves neither Milk nor Formula picked; the app shows no Feed sheet, Milk or Formula at all.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the picked contents again clears it
Given the Bottle step with Formula picked
When the parent taps Formula again
Then neither Milk nor Formula is picked
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (38)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 411,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 411,712">

3. 👁 watched, 4.1 s after click at 411,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 411,712">

4. 👁 watched, 6.1 s after click at 411,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 411,712">

5. 👁 watched, 8.1 s after click at 411,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 411,712">

6. 👁 watched, click at 411,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 411,712">

7. 👁 watched, 3.1 s after click at 411,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 411,712">

8. 👁 watched, 6.1 s after click at 411,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 6.1 s after click at 411,712">

9. 👁 watched, click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 160,712">

10. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 160,712">

11. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 160,712">

12. 👁 watched, 3.1 s after click at 160,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 160,712">

13. 👁 watched, click at 102,390<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 102,390">

14. 👁 watched, 1.1 s after click at 102,390<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 102,390">

15. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 102,390">

16. 👁 watched, click at 359,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 359,712">

17. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 359,712">

18. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 6.1 s after click at 359,712">

19. 👁 watched, wait 10 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, wait 10 s">

20. 👁 watched, 3.1 s after wait 10 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after wait 10 s">

21. 👁 watched, 6.1 s after wait 10 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 6.1 s after wait 10 s">

22. 👁 watched, click at 160,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 160,712">

23. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 160,712">

24. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 160,712">

25. 👁 watched, 3.1 s after click at 160,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.1 s after click at 160,712">

26. 👁 watched, click at 66,163<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 66,163">

27. 👁 watched, 2.1 s after click at 66,163<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 66,163">

28. 👁 watched, 4.1 s after click at 66,163<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 4.1 s after click at 66,163">

29. 👁 watched, 6.1 s after click at 66,163<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 6.1 s after click at 66,163">

30. 👁 watched, 8.1 s after click at 66,163<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 8.1 s after click at 66,163">

31. 👁 watched, click at 160,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 160,712">

32. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 160,712">

33. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 160,712">

34. 👁 watched, 3.1 s after click at 160,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 3.1 s after click at 160,712">

35. 👁 watched, click at 102,390<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 102,390">

36. 👁 watched, 3.1 s after click at 102,390<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.1 s after click at 102,390">

37. 👁 watched, 6.1 s after click at 102,390<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 6.1 s after click at 102,390">

38. 👁 watched, 9.1 s after click at 102,390<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 9.1 s after click at 102,390">

**The screen it ended on**, after: click at 411,712

<img src="final.png" width="512" alt="tapping the picked contents again clears it: the final screen">
