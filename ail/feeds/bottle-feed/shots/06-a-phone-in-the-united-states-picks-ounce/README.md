# BottleFeed · a phone in the United States picks ounces

✅ **Holds.** On a US phone in the Bottle step, the amount read "4 fl oz" with the slider at step 8 (seen on the earlier screen), and with the slider dragged to its end it now reads "10 fl oz".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a phone in the United States picks ounces
Given a phone in the United States, and the Bottle step
When the parent slides the amount 8 steps
Then the amount reads "4 fl oz", and at the slider's end "10 fl oz"
```

**Test data**

- a freshly installed app on a US phone, onboarding skipped, no feeds logged
- the Bottle step opened from Feed, with the amount slid to step 8 (4 fl oz) and then to the end (10 fl oz), not logged

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,429">

7. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 160,429">

8. 👁 watched, click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 288,23">

9. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.2 s after click at 288,23">

10. 👁 watched, click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 85,553">

11. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 85,553">

12. 👁 watched, click at 158,503<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 158,503">

13. 👁 watched, 1.1 s after click at 158,503<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 158,503">

14. 👁 watched, drag from 22,592 to 131,592<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, drag from 22,592 to 131,592">

15. after: click at 359,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 359,712">

16. after: click at 134,592<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 134,592">

**The screen it ended on**, after: drag from 133,592 to 305,592

<img src="final.png" width="512" alt="a phone in the United States picks ounces: the final screen">
