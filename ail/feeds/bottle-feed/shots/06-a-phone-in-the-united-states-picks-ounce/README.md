# BottleFeed · a phone in the United States picks ounces

✅ **Holds.** On the US phone's Bottle step, the amount read "4 fl oz" with the slider at step 8 of 20, and it now reads "10 fl oz" with the thumb at the slider's far right end.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a phone in the United States picks ounces
Given a phone in the United States, and the Bottle step
When the parent slides the amount 8 steps
Then the amount reads "4 fl oz", and at the slider's end "10 fl oz"
```

**Test data**

- a fresh install on a US phone, onboarding skipped, with no feeds logged
- an unsaved Bottle step opened from Feed, with the amount slid to 4 fl oz and then to 10 fl oz

**Steps** (11)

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

7. after: click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 85,553">

8. after: click at 160,503<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,503">

9. after: drag from 22,592 to 132,592<br>
   <img src="step-09.png" width="512" alt="step 9: after: drag from 22,592 to 132,592">

10. after: click at 134,592<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 134,592">

11. after: drag from 133,592 to 298,592<br>
   <img src="step-11.png" width="512" alt="step 11: after: drag from 133,592 to 298,592">

**The screen it ended on**, after: click at 297,592

<img src="final.png" width="512" alt="a phone in the United States picks ounces: the final screen">
