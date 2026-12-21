# AddBaby · what add a baby asks

✅ **Holds.** After tapping "Add a baby" a dialog opened over Settings. It reads "Add a baby" and has a Name field and a "+ Add birth date" pill. It explains why a birth date helps ("The birth date is optional, but it improves the predictions and estimates: they then follow the baby's age.") and where the data goes ("Names and birth dates stay on this phone and your watch."). Cancel and Add buttons are at the end. TalkBack reads the same list.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what add a baby asks
Given Settings with one baby, "Noa"
When the parent taps "Add a baby"
Then a dialog reads "Add a baby" with a Name field, "Add birth date", why a birth date helps, where names and birth dates go, Cancel and Add
```

**Test data**

- typed “Noa”
- a fresh US install with one baby named "Noa", set up during onboarding

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “Noa” at 159,150<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “Noa” at 159,150">

3. after: press Control+A<br>
   <img src="step-03.png" width="512" alt="step 3: after: press Control+A">

4. after: type “Noa”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “Noa”">

5. after: click at 364,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 364,712">

6. after: type “Noa” at 159,150<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “Noa” at 159,150">

7. after: click at 159,375<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,375">

8. after: click at 159,605<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,605">

9. after: click at 159,605<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,605">

10. after: click at 159,605<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,605">

11. after: click at 159,605<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,605">

12. after: click at 159,605<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,605">

13. after: click at 159,605<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,605">

14. after: wait 2 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 2 s">

15. after: click at 289,27<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 289,27">

**The screen it ended on**, after: click at 73,317

<img src="final.png" width="512" alt="what add a baby asks: the final screen">
