# RemoveBaby · removing asks first

✅ **Holds.** After tapping the trash button spoken "Remove Ida · button", a dialog shows the title "Remove Ida?" and the body "Their log is deleted from this phone and your watch. This can't be undone.", with Cancel and Remove buttons (the screen reader also reads Cancel · button and Remove · button).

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
- a fresh US install with the first baby named Noa during onboarding
- a second baby, Ida, added in Settings › Babies

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: type “Noa” at 159,150<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “Noa” at 159,150">

4. after: click at 159,375<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,375">

5. after: click at 159,605<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,605">

6. after: click at 159,605<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,605">

7. after: click at 159,605<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,605">

8. after: click at 159,605<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,605">

9. after: click at 159,605<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,605">

10. after: click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 289,27">

11. after: click at 72,317<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 72,317">

12. after: type “Ida” at 159,89<br>
   <img src="step-12.png" width="512" alt="step 12: after: type “Ida” at 159,89">

13. after: click at 275,287<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 275,287">

**The screen it ended on**, after: click at 282,332

<img src="final.png" width="512" alt="removing asks first: the final screen">
