# Babies · naming the baby in settings

✅ **Holds.** After typing "Noa" into Settings › Baby › Name on a new install (first run skipped, top bar read "Baby") and going back to Home, Home's top bar reads "Noa", and the screen reader list also reads "Noa".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: naming the baby in settings
Given a new install, its first run skipped, with one unnamed baby
When the parent types "Noa" into Settings › Baby › Name and goes back to Home
Then Home's top bar reads "Noa"
```

**Test data**

- typed “Noa”
- a new US install with its first run skipped and one unnamed baby
- the baby's name, "Noa", typed in Settings › Baby › Name

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 289,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 289,27">

8. after: wait 1.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1.5 s">

9. after: type “Noa” at 160,226<br>
   <img src="step-09.png" width="512" alt="step 9: after: type “Noa” at 160,226">

**The screen it ended on**, after: click at 26,27

<img src="final.png" width="512" alt="naming the baby in settings: the final screen">
