# Babies · naming the baby in settings

✅ **Holds.** After typing "Noa" into Settings › Baby › Name and going back, Home's top bar reads "Noa", and the screen reader reads it too.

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
- removed a leftover second baby "Ida" from an earlier scenario, leaving one unnamed baby

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 370,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 370,711">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: click at 289,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 289,26">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: click at 282,333<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 282,333">

7. after: click at 264,134<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 264,134">

8. after: click at 160,429<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,429">

9. after: click at 289,26<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 289,26">

10. after: type “Noa” at 159,226<br>
   <img src="step-10.png" width="512" alt="step 10: after: type “Noa” at 159,226">

11. after: click at 26,26<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 26,26">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="naming the baby in settings: the final screen">
