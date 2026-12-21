# BreastFeed · logging a breast feed with its order

✅ **Holds.** After tapping Log feed the Breast sheet closed. No receipt or snackbar appeared on any of the 6 screens watched over 3.2 s. The "Couldn't save · Tap to retry" chip was already there before the feed (seen at step 7) and is the phone's missing-Play-services notice. The Lamp reads "Last fed" over "21 m" with "5:35 AM · Left → Right". TalkBack reads it as "Last feed, breast, left then right, 21 minutes ago, at 5:35 AM". 5:35 AM is 20 minutes before the sheet opened ("was 5:55"). The clock runs in real time and a minute passed during setup, so the count reads 21 m and not 20 m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with its order
Given the Breast step of a sheet nudged back 20 minutes, with Left and then Right ticked
When the parent taps Log feed
Then the sheet closes and no receipt follows
And the Lamp reads "Last fed" 20 minutes ago, with the feed's time and "Left → Right"
```

**Test data**

- a breast feed at 5:35 AM (20 minutes before the sheet opened at 5:55), with Left ticked first and Right second

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

6. after: click at 52,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,371">

7. after: click at 195,371<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 195,371">

8. after: click at 159,431<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,431">

9. after: click at 86,566<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 86,566">

10. after: click at 231,566<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 231,566">

11. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 233,647">

12. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 233,647">

13. 👁 watched, 1.7 s after click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.7 s after click at 233,647">

14. 👁 watched, 2.2 s after click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.2 s after click at 233,647">

15. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.6 s after click at 233,647">

16. 👁 watched, 3.2 s after click at 233,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.2 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="logging a breast feed with its order: the final screen">
