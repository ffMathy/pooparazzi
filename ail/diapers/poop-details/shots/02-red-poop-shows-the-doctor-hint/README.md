# PoopDetails · red poop shows the doctor hint

✅ **Holds.** With Poop ticked, picking Red picked the chip and the sheet read "Pale, red or black poop can be a reason to call your doctor or health visitor." (seen after the earlier tap, not on these screens). After the second tap the hint is gone and no colour chip is picked. The screen reader list also went from 11 extra lines to 10, so the hint line is gone.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: red poop shows the doctor hint
Given the Diaper sheet with Poop ticked
When the parent picks Red
Then the sheet reads "Pale, red or black poop can be a reason to call your doctor or health visitor."
And a second tap on Red clears it, and the hint is gone
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 131,483<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 131,483">

3. after: click at 131,441<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 131,441">

4. after: click at 131,483<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 131,483">

5. after: click at 131,441<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 131,441">

6. after: click at 131,483<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 131,483">

7. after: click at 131,441<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 131,441">

8. 👁 watched, 0.6 s after click at 131,483<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 131,483">

9. 👁 watched, 1.1 s after click at 131,483<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 131,483">

10. 👁 watched, click at 131,441<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 131,441">

11. 👁 watched, 0.6 s after click at 131,441<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 131,441">

12. 👁 watched, 1.1 s after click at 131,441<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 131,441">

13. 👁 watched, 1.6 s after click at 131,441<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 131,441">

**The screen it ended on**, after: click at 131,483

<img src="final.png" width="512" alt="red poop shows the doctor hint: the final screen">
