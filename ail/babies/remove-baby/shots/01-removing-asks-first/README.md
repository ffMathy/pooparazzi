# RemoveBaby · removing asks first

❌ **Does not hold.** The app never shows a screen. After New: US (pressed twice) and New: UK, with more than 30 s of waiting each time, the phone close-up stays black and the screen reader only reads "(a fresh install: the app starts again)". It had gone blank after a double-click in the onboarding name field, and no reinstall brought it back. So Settings with Noa and Ida can't be reached, and the "Remove Ida?" dialog can't be checked.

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

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “Noa” at 159,150<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “Noa” at 159,150">

3. after: press Control+A<br>
   <img src="step-03.png" width="512" alt="step 3: after: press Control+A">

4. after: type “Noa”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “Noa”">

5. after: double-click at 75,150<br>
   <img src="step-05.png" width="512" alt="step 5: after: double-click at 75,150">

6. after: click at 363,711<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 363,711">

7. after: click at 439,711<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 439,711">

**The screen it ended on**, after: wait 10 s

<img src="final.png" width="512" alt="removing asks first: the final screen">
