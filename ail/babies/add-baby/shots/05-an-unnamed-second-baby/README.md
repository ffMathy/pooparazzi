# AddBaby · an unnamed second baby

✅ **Holds.** After adding a baby without a name, the Settings reader list had buttons spoken "Remove Baby 1" and "Remove Baby 2". Back on Home, the top bar is read as "Baby 1. Switch baby · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an unnamed second baby
Given Settings with one unnamed baby
When the parent adds a baby without a name
Then the remove buttons are spoken "Remove Baby 1" and "Remove Baby 2"
And Home's top bar is spoken "Baby 1. Switch baby"
```

**Test data**

- one unnamed baby: onboarding's baby step skipped
- a second baby added with Add and no name

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “” at 158,226<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “” at 158,226">

3. after: click at 158,226<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 158,226">

4. after: press Backspace<br>
   <img src="step-04.png" width="512" alt="step 4: after: press Backspace">

5. after: press Backspace<br>
   <img src="step-05.png" width="512" alt="step 5: after: press Backspace">

6. after: press Backspace<br>
   <img src="step-06.png" width="512" alt="step 6: after: press Backspace">

7. after: click at 159,429<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,429">

8. after: click at 289,26<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 289,26">

9. after: click at 72,318<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 72,318">

10. after: click at 275,289<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 275,289">

11. after: scroll down at 160,400<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 160,400">

12. after: click at 26,26<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 26,26">

**The screen it ended on**, after: click at 265,548

<img src="final.png" width="512" alt="an unnamed second baby: the final screen">
