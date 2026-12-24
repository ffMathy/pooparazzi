# RemoveBaby · removing asks first

✅ **Holds.** In Settings with babies Noa and Ida, tapping the trash button in Ida's field opened a dialog titled "Remove Ida?" with the text "Their log is deleted from this phone and your watch. This can't be undone." and the buttons Cancel and Remove; the screen reader list reads the same.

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
- a fresh US install with a first baby named "Noa"
- a second baby named "Ida", added in Settings with no birth date

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: type “Noa” at 160,151<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “Noa” at 160,151">

4. after: click at 160,376<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,376">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 289,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 289,26">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 73,317<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 73,317">

9. after: type “Ida” at 160,89<br>
   <img src="step-09.png" width="512" alt="step 9: after: type “Ida” at 160,89">

10. after: click at 275,288<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 275,288">

**The screen it ended on**, after: click at 283,332

<img src="final.png" width="512" alt="removing asks first: the final screen">
