# AddBaby · an unnamed second baby

✅ **Holds.** After adding an unnamed baby to the one unnamed baby, the TalkBack list in Settings read "Remove Baby 1" and "Remove Baby 2" (seen before going back). On Home it now reads "Baby 1. Switch baby · button", and the top bar shows "Baby 1" with a chevron.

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

- the one existing baby's name (Noa) cleared, so it is unnamed
- a second baby added with no name and no birth date

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “” at 159,226<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “” at 159,226">

3. after: click at 159,226<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,226">

4. after: press Control+A<br>
   <img src="step-04.png" width="512" alt="step 4: after: press Control+A">

5. after: press BackSpace<br>
   <img src="step-05.png" width="512" alt="step 5: after: press BackSpace">

6. after: press BackSpace<br>
   <img src="step-06.png" width="512" alt="step 6: after: press BackSpace">

7. after: press BackSpace<br>
   <img src="step-07.png" width="512" alt="step 7: after: press BackSpace">

8. after: click at 73,319<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 73,319">

9. after: click at 275,289<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 275,289">

10. after: click at 26,26<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 26,26">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="an unnamed second baby: the final screen">
