# Babies · naming the baby in settings

✅ **Holds.** After typing "Noa" into Settings › Baby › Name and going back, Home's top bar reads "Noa" (the screen reader list also reads "Noa"); before that it read "Baby".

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
- a new US install with its first run skipped and one unnamed baby, then named "Noa" in Settings

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 356,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 356,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 289,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,26">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: type “Noa” at 160,227<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “Noa” at 160,227">

**The screen it ended on**, after: click at 26,27

<img src="final.png" width="512" alt="naming the baby in settings: the final screen">
