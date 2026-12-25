# Widgets · Feed on a widget opens the Feed sheet

✅ **Holds.** Tapping the 4×2 widget's Feed button (spoken "Log feed") opened the app on Home with the Feed sheet, titled "Feed · 6:14 AM" (the time at the tap), showing Breast, Bottle, Food and Just the time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feed on a widget opens the Feed sheet
Given a 4×2 widget on the home screen
When the parent taps its Feed button, spoken "Log feed"
Then the app opens on Home with the Feed sheet, titled "Feed ·" the time now, with Breast, Bottle, Food and Just the time
```

**Test data**

- a freshly installed US phone with no logs, onboarding skipped, with the 4×2 widget on its home screen

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 604,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 604,712">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,429">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 288,23">

8. after: click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,712">

9. 👁 watched, 1.1 s after click at 66,163<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 66,163">

10. 👁 watched, 2.1 s after click at 66,163<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 66,163">

11. 👁 watched, 3.1 s after click at 66,163<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 66,163">

**The screen it ended on**, after: click at 66,163

<img src="final.png" width="512" alt="Feed on a widget opens the Feed sheet: the final screen">
