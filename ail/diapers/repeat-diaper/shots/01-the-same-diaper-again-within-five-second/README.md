# RepeatDiaper · the same diaper again within five seconds

✅ **Holds.** The second tap on Diaper came about 2.1 s of phone time after the first (7 steps of 0.3 s). After saving a pee again, the notice read "Pee" over "Already logged at 1:12 PM", the first pee's time, in place of Today. It stayed for about five 0.3 s steps after it was first seen, roughly the two seconds stated. It is now gone, and Today is back in its place showing 0 feeds, 1 pee, 0 poop; the last diaper is still Pee at 1:12 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same diaper again within five seconds
Given a pee saved from the Diaper sheet a moment ago
When the parent taps Diaper again within five seconds of the first tap on Diaper, and saves a pee
Then the notice reads "Pee" over "Already logged at" the first change's time
And two seconds later the notice is gone, and Today is back in its place, still counting 1 pee
```

**Test data**

- a fresh app (New: US) with onboarding skipped and the clock stepped at 0.3 s a step
- a pee saved from the Diaper sheet at 1:12 PM
- a second pee saved from the Diaper sheet, opened about 2.1 s after the first tap on Diaper, refused as a repeat

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 957,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 957,498">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 710,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 710,712">

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

8. after: click at 710,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 710,712">

9. after: click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 830,712">

10. after: click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 830,712">

11. after: click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 359,712">

12. after: click at 160,429<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,429">

13. after: click at 288,23<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 288,23">

14. after: click at 710,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 710,712">

15. after: click at 710,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 710,712">

16. after: click at 233,553<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 233,553">

17. after: click at 87,566<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 87,566">

18. after: click at 87,566<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 87,566">

19. after: click at 233,647<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 233,647">

20. after: click at 233,553<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 233,553">

21. after: click at 830,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 830,712">

22. after: click at 87,566<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 87,566">

23. after: click at 830,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
