# BottleFeed · picking the contents and the amount

✅ **Holds.** With Formula picked (filled, with a check), the amount read "120 ml" after the slider was moved 12 steps (step 14). Then at the slider's end the amount reads "300 ml", with Formula still picked. The 12 steps were reached through several drags, key presses and a click, not one slide.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: picking the contents and the amount
Given a phone in the United Kingdom, and the Bottle step
When the parent picks Formula and slides the amount 12 steps
Then Formula is picked and the amount reads "120 ml"
And at the slider's end the amount reads "300 ml"
```

**Test data**

- a new UK phone with onboarding skipped, with the Feed sheet opened to its Bottle step

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,711">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

6. after: click at 160,502<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,502">

7. after: click at 216,473<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 216,473">

8. after: drag from 21,591 to 129,591<br>
   <img src="step-08.png" width="512" alt="step 8: after: drag from 21,591 to 129,591">

9. after: drag from 115,591 to 134,591<br>
   <img src="step-09.png" width="512" alt="step 9: after: drag from 115,591 to 134,591">

10. after: click at 132,591<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 132,591">

11. after: drag from 132,591 to 300,591<br>
   <img src="step-11.png" width="512" alt="step 11: after: drag from 132,591 to 300,591">

**The screen it ended on**, after: click at 297,591

<img src="final.png" width="512" alt="picking the contents and the amount: the final screen">
