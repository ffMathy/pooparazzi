# BottleFeed · picking the contents and the amount

❌ **Does not hold.** The app never showed a screen, so the Bottle step could not be reached. After New: UK (twice), opening Pooparazzi from its home screen icon, and New: Denmark, the phone stayed black each time, well past the ~10 s the window states for a fresh install, and the screen reader panel still reads only "(a fresh install: the app starts again)". The phone's home screen did show, so the display works. The scenario says Formula is picked and the amount reads "120 ml", then "300 ml" at the slider's end; none of this was shown or could be checked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: picking the contents and the amount
Given a phone in the United Kingdom, and the Bottle step
When the parent picks Formula and slides the amount 12 steps
Then Formula is picked and the amount reads "120 ml"
And at the slider's end the amount reads "300 ml"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 411,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 411,712">

3. 👁 watched, wait 5 s<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, wait 5 s">

4. 👁 watched, 2.6 s after wait 5 s<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.6 s after wait 5 s">

5. 👁 watched, 5.1 s after wait 5 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 5.1 s after wait 5 s">

6. 👁 watched, 7.6 s after wait 5 s<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 7.6 s after wait 5 s">

7. 👁 watched, click at 411,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 411,712">

8. 👁 watched, 3.1 s after click at 411,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 411,712">

9. 👁 watched, 6.1 s after click at 411,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 6.1 s after click at 411,712">

10. 👁 watched, wait 5 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, wait 5 s">

11. 👁 watched, 3.1 s after wait 5 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after wait 5 s">

12. 👁 watched, 6.1 s after wait 5 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 6.1 s after wait 5 s">

13. 👁 watched, click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 160,712">

14. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 160,712">

15. 👁 watched, 4.1 s after click at 160,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 160,712">

16. 👁 watched, click at 102,390<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 102,390">

17. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 102,390">

18. 👁 watched, 4.1 s after click at 102,390<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.1 s after click at 102,390">

19. 👁 watched, wait 5 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, wait 5 s">

20. 👁 watched, 3.1 s after wait 5 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.1 s after wait 5 s">

21. 👁 watched, 6.1 s after wait 5 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 6.1 s after wait 5 s">

22. 👁 watched, click at 464,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 464,712">

23. 👁 watched, 3.1 s after click at 464,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.1 s after click at 464,712">

24. 👁 watched, 6.1 s after click at 464,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 6.1 s after click at 464,712">

25. 👁 watched, wait 5 s<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, wait 5 s">

26. 👁 watched, 3.1 s after wait 5 s<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after wait 5 s">

27. 👁 watched, 6.1 s after wait 5 s<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 6.1 s after wait 5 s">

28. 👁 watched, 9.1 s after wait 5 s<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 9.1 s after wait 5 s">

**The screen it ended on**, after: click at 411,712

<img src="final.png" width="512" alt="picking the contents and the amount: the final screen">
