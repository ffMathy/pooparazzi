# RemoveBaby · removing asks first

✅ **Holds.** With Settings listing Noa and Ida, tapping the bin in Ida's field opened a dialog titled "Remove Ida?" with the text "Their log is deleted from this phone and your watch. This can't be undone." and the buttons Cancel and Remove. The screen reader list shows the same title, text and buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: removing asks first
Given Settings with two babies, "Noa" and "Ida"
When the parent taps the button spoken "Remove Ida"
Then a dialog asks "Remove Ida?" with "Their log is deleted from this phone and your watch. This can't be undone.", Cancel and Remove
```

**Test data**

- typed “Noa”
- typed “Ida”
- a fresh app (New: US) with the first baby named "Noa" in the intro
- a second baby, "Ida", added in Settings with Add a baby

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 289,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 289,26">

5. after: scroll down at 160,450<br>
   <img src="step-05.png" width="512" alt="step 5: after: scroll down at 160,450">

6. after: scroll down at 640,120<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 640,120">

7. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 359,712">

8. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 6.1 s after click at 359,712">

9. 👁 watched, type “Noa” at 159,151<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, type “Noa” at 159,151">

10. after: click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 359,712">

11. after: click at 160,376<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,376">

12. after: click at 288,23<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 288,23">

13. after: click at 289,26<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 289,26">

14. 👁 watched, 1.1 s after click at 73,317<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 73,317">

15. 👁 watched, type “Ida” at 159,89<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, type “Ida” at 159,89">

16. after: click at 73,317<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 73,317">

17. 👁 watched, 1.1 s after click at 275,288<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 275,288">

18. 👁 watched, click at 283,332<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 283,332">

19. 👁 watched, 1.1 s after click at 283,332<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 283,332">

20. 👁 watched, 2.1 s after click at 283,332<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 283,332">

**The screen it ended on**, after: click at 275,288

<img src="final.png" width="512" alt="removing asks first: the final screen">
