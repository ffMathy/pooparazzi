# RemoveBaby · removing asks first

✅ **Holds.** After tapping the remove button next to Ida's field (the screen reader names it "Remove Ida · button"), a dialog shows the title "Remove Ida?". Its body reads "Their log is deleted from this phone and your watch. This can't be undone.", and it has a Cancel button and a Remove button.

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
- a fresh install (New: US) with first baby named Noa during onboarding
- a second baby "Ida" added in Settings via Add a baby

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “Noa” at 159,150<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “Noa” at 159,150">

3. after: type “Noa”<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “Noa”">

4. after: click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 363,712">

5. after: type “Noa” at 159,150<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “Noa” at 159,150">

6. after: click at 159,375<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,375">

7. after: click at 159,605<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,605">

8. after: click at 288,22<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 288,22">

9. after: click at 289,26<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 289,26">

10. after: click at 73,317<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 73,317">

11. after: type “Ida” at 159,89<br>
   <img src="step-11.png" width="512" alt="step 11: after: type “Ida” at 159,89">

12. after: click at 275,288<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 275,288">

**The screen it ended on**, after: click at 282,332

<img src="final.png" width="512" alt="removing asks first: the final screen">
