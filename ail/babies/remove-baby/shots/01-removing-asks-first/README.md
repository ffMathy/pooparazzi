# RemoveBaby · removing asks first

✅ **Holds.** With Noa and Ida listed in Settings, tapping the trash button on Ida's field (spoken "Remove Ida · button" in the screen reader list) opened a dialog titled "Remove Ida?" with the text "Their log is deleted from this phone and your watch. This can't be undone." and the buttons Cancel and Remove.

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
- a first baby named Noa, entered in onboarding on a fresh US install
- a second baby named Ida, added in Settings with Add a baby

**Steps** (11)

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

6. after: click at 289,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 289,27">

7. after: click at 73,317<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 73,317">

8. after: type “Ida” at 160,89<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “Ida” at 160,89">

9. after: click at 275,288<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 275,288">

10. after: click at 283,332<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 283,332">

11. after: scroll down at 640,130<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 640,130">

**The screen it ended on**, after: scroll up at 640,130

<img src="final.png" width="512" alt="removing asks first: the final screen">
