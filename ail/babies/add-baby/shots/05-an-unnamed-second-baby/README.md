# AddBaby · an unnamed second baby

✅ **Holds.** After adding a baby with the Name left empty, Settings' screen reader list read "Remove Baby 1 · button" and "Remove Baby 2 · button"; back on Home the top bar is spoken "Baby 1. Switch baby · button" and shows "Baby 1" with a chevron.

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

- a fresh US install with one unnamed baby (naming skipped in onboarding)
- a second baby added from Settings with the Name left empty and no birth date

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: click at 73,319<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 73,319">

8. after: click at 275,289<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 275,289">

9. after: scroll down at 640,120<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 640,120">

10. after: click at 26,27<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 26,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="an unnamed second baby: the final screen">
