# RemoveBaby · removing the current baby

✅ **Holds.** After removing Ida (the current baby) in Settings, Home's top bar reads "Noa" and Home shows Noa's figures (Last fed 7h 10m, Awake 4h 40m). The screen reader also lists "Noa" after the top-bar buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: removing the current baby
Given two babies, "Noa" and "Ida", with Ida the current baby on Home
When the parent removes Ida in Settings
Then Home shows Noa, its top bar reading "Noa"
```

**Test data**

- typed “Ida”
- a second baby "Ida" added in Settings next to Noa
- Ida made the current baby on Home through the top-bar switcher, then removed in Settings with Remove Ida → Remove

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 73,317<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 73,317">

5. after: type “Ida” at 159,89<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “Ida” at 159,89">

6. after: click at 275,287<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 275,287">

7. after: click at 26,26<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 26,26">

8. after: click at 159,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,647">

9. after: click at 289,27<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 289,27">

10. after: click at 283,332<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 283,332">

11. after: click at 263,134<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 263,134">

**The screen it ended on**, after: click at 26,26

<img src="final.png" width="512" alt="removing the current baby: the final screen">
