# BottleFeed · the Bottle step

❌ **Does not hold.** The app never draws, so the Given could not be reached and Bottle was never tapped. The phone area is black and the TalkBack list and close-up are empty. This was the same after three presses of New: UK and one of New: US, after waits of about 20 s or more, after opening the app from the home screen widget's Feed and from its Pooparazzi icon, and with the clock stepped plus Wait one step. The phone's home screen does draw when Home is pressed. The spec says the sheet reads "Bottle" over the time with the nudges, "Contents · Optional" over Milk and Formula, "Amount · Optional" with "No amount", then Log feed; none of these is shown. The cause, whether the app or the phone it runs on here, can't be told from the screen.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Bottle step
Given a phone in the United Kingdom, and the Feed sheet opened now
When the parent taps Bottle
Then the sheet's title reads "Bottle" over the time, and the nudges stay
And it reads "Contents · Optional" over Milk and Formula, neither picked
And "Amount · Optional" over the amount slider, which reads "No amount", then Log feed
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (46)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 411,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 411,712">

3. 👁 watched, 3.1 s after click at 411,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 411,712">

4. 👁 watched, 6.1 s after click at 411,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 411,712">

5. 👁 watched, click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,712">

6. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 160,712">

7. 👁 watched, 4.1 s after click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 4.1 s after click at 160,712">

8. 👁 watched, click at 66,163<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 66,163">

9. 👁 watched, 2.1 s after click at 66,163<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 66,163">

10. 👁 watched, wait 5 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, wait 5 s">

11. 👁 watched, 2.1 s after wait 5 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after wait 5 s">

12. 👁 watched, 4.1 s after wait 5 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.1 s after wait 5 s">

13. 👁 watched, click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 160,712">

14. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 160,712">

15. 👁 watched, 4.1 s after click at 160,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 160,712">

16. 👁 watched, 6.1 s after click at 160,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 6.1 s after click at 160,712">

17. 👁 watched, click at 102,390<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 102,390">

18. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 102,390">

19. 👁 watched, 4.1 s after click at 102,390<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 102,390">

20. 👁 watched, 6.1 s after click at 102,390<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 6.1 s after click at 102,390">

21. 👁 watched, 8.1 s after click at 102,390<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 8.1 s after click at 102,390">

22. 👁 watched, wait 10 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, wait 10 s">

23. 👁 watched, 2.6 s after wait 10 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.6 s after wait 10 s">

24. 👁 watched, 5.1 s after wait 10 s<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 5.1 s after wait 10 s">

25. 👁 watched, 7.6 s after wait 10 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 7.6 s after wait 10 s">

26. 👁 watched, click at 359,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 359,712">

27. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 3.1 s after click at 359,712">

28. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 6.1 s after click at 359,712">

29. 👁 watched, wait 10 s<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, wait 10 s">

30. 👁 watched, 3.1 s after wait 10 s<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.1 s after wait 10 s">

31. 👁 watched, 6.1 s after wait 10 s<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 6.1 s after wait 10 s">

32. 👁 watched, click at 160,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 160,712">

33. 👁 watched, 3.1 s after click at 160,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.1 s after click at 160,712">

34. 👁 watched, 6.1 s after click at 160,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 6.1 s after click at 160,712">

35. 👁 watched, click at 711,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 711,712">

36. 👁 watched, 1.1 s after click at 711,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 711,712">

37. 👁 watched, click at 411,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 411,712">

38. 👁 watched, 3.1 s after click at 411,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 3.1 s after click at 411,712">

39. 👁 watched, 6.1 s after click at 411,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 6.1 s after click at 411,712">

40. 👁 watched, click at 711,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 711,712">

41. 👁 watched, 2.1 s after click at 711,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.1 s after click at 711,712">

42. 👁 watched, 4.1 s after click at 711,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 4.1 s after click at 711,712">

43. 👁 watched, click at 830,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 830,712">

44. 👁 watched, 2.1 s after click at 830,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 2.1 s after click at 830,712">

45. 👁 watched, 4.1 s after click at 830,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 4.1 s after click at 830,712">

46. 👁 watched, 6.1 s after click at 830,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 6.1 s after click at 830,712">

**The screen it ended on**, after: click at 411,712

<img src="final.png" width="512" alt="the Bottle step: the final screen">
