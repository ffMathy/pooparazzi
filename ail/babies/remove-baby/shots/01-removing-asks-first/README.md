# RemoveBaby · removing asks first

✅ **Holds.** After tapping the remove (trash) button on Ida's name field, with Settings listing two babies Noa and Ida, a dialog shows the title "Remove Ida?" and the body "Their log is deleted from this phone and your watch. This can't be undone.", with Cancel and Remove buttons. The screen reader reads it as: Dialog, Remove Ida?, body, Cancel · button, Remove · button.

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
- the first baby named Noa, and a second baby Ida added in Settings

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 26,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 26,26">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 289,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 289,26">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. after: type “Noa” at 159,226<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “Noa” at 159,226">

7. after: click at 73,317<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 73,317">

8. after: type “Ida” at 159,89<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “Ida” at 159,89">

9. after: click at 275,288<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 275,288">

**The screen it ended on**, after: click at 283,332

<img src="final.png" width="512" alt="removing asks first: the final screen">
