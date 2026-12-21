# BreastFeed · logging a breast feed with its order

✅ **Holds.** After tapping Log feed the sheet closed and no receipt appeared in 8 screens over about 4 s. The Lamp reads "Last fed" over "20 m" with "5:28 PM · Left → Right" (spoken "Last feed, breast, left then right, 20 minutes ago, at 5:28 PM"). The small "Couldn't save" icon is the harness's no-Play-services notice, not a receipt.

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

- a new US install, onboarding skipped, with one breast feed logged 20 minutes back (5:28 PM), Left then Right

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 53,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 53,371">

7. after: click at 196,371<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 196,371">

8. after: click at 159,431<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,431">

9. after: click at 86,566<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 86,566">

10. after: click at 231,566<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 231,566">

11. 👁 watched, 0.7 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.7 s after click at 233,647">

12. 👁 watched, 1.2 s after click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.2 s after click at 233,647">

13. 👁 watched, 1.7 s after click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.7 s after click at 233,647">

14. 👁 watched, 2.2 s after click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.2 s after click at 233,647">

15. 👁 watched, 2.7 s after click at 233,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.7 s after click at 233,647">

16. 👁 watched, 3.2 s after click at 233,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.2 s after click at 233,647">

17. 👁 watched, 3.7 s after click at 233,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.7 s after click at 233,647">

18. 👁 watched, 4.2 s after click at 233,647<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.2 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="logging a breast feed with its order: the final screen">
