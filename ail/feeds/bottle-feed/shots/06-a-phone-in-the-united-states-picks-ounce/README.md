# BottleFeed · a phone in the United States picks ounces

✅ **Holds.** On a fresh US phone (New: US), in the Bottle step, the amount read "4 fl oz" with the slider 8 steps up from "No amount", and with the thumb dragged to the slider's end it now reads "10 fl oz".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a phone in the United States picks ounces
Given a phone in the United States, and the Bottle step
When the parent slides the amount 8 steps
Then the amount reads "4 fl oz", and at the slider's end "10 fl oz"
```

**Test data**

- a freshly installed app on a United States phone, onboarding skipped, no feeds logged
- a Bottle step with the amount slid to 4 fl oz (8 steps), then to 10 fl oz (the end), not logged

**Steps** (19)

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

6. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.2 s after click at 288,23">

7. 👁 watched, click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 85,553">

8. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 85,553">

9. 👁 watched, click at 159,503<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 159,503">

10. 👁 watched, 1.1 s after click at 159,503<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 159,503">

11. 👁 watched, drag from 21,592 to 131,592<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, drag from 21,592 to 131,592">

12. 👁 watched, 0.8 s after drag from 21,592 to 131,592<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.8 s after drag from 21,592 to 131,592">

13. 👁 watched, drag from 120,592 to 135,592<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, drag from 120,592 to 135,592">

14. 👁 watched, 0.8 s after drag from 120,592 to 135,592<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.8 s after drag from 120,592 to 135,592">

15. 👁 watched, drag from 120,592 to 141,592<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, drag from 120,592 to 141,592">

16. 👁 watched, 0.8 s after drag from 120,592 to 141,592<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.8 s after drag from 120,592 to 141,592">

17. 👁 watched, drag from 133,592 to 312,592<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, drag from 133,592 to 312,592">

18. 👁 watched, 0.8 s after drag from 133,592 to 312,592<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.8 s after drag from 133,592 to 312,592">

19. 👁 watched, 1.5 s after drag from 133,592 to 312,592<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.5 s after drag from 133,592 to 312,592">

**The screen it ended on**, after: click at 288,23

<img src="final.png" width="512" alt="a phone in the United States picks ounces: the final screen">
