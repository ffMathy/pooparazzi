# BreastFeed · logging a breast feed with its order

✅ **Holds.** After one tap on Log feed the sheet closed, and none of the 10 screens watched over about 5 s showed a receipt. The Lamp reads "Last fed", "20 m", "2:51 PM · Left → Right", and the screen reader says "Last feed, breast, left then right, 20 minutes ago, at 2:51 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with its order
Given a new install with no feeds, and the Breast step of a sheet nudged back 20 minutes, with Left and then Right ticked
When the parent taps Log feed
Then the sheet closes and no receipt follows
And the Lamp reads "Last fed" 20 minutes ago, with the feed's time and "Left → Right"
```

**Test data**

- a new US install with no feeds, onboarding skipped
- a breast feed at 2:51 PM, nudged back 20 minutes from 3:11 PM (-15m, -5m), with Left and then Right ticked

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 52,372<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,372">

7. after: click at 195,372<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 195,372">

8. after: click at 160,431<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,431">

9. after: click at 86,566<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 86,566">

10. after: click at 231,566<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 231,566">

11. 👁 watched, 0.6 s after click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 234,647">

12. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 234,647">

13. 👁 watched, 1.6 s after click at 234,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 234,647">

14. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 234,647">

15. 👁 watched, 2.6 s after click at 234,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.6 s after click at 234,647">

16. 👁 watched, 3.1 s after click at 234,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 234,647">

17. 👁 watched, 3.6 s after click at 234,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.6 s after click at 234,647">

18. 👁 watched, 4.1 s after click at 234,647<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.1 s after click at 234,647">

19. 👁 watched, 4.6 s after click at 234,647<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.6 s after click at 234,647">

20. 👁 watched, 5.1 s after click at 234,647<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 5.1 s after click at 234,647">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="logging a breast feed with its order: the final screen">
