# QuickWidget · Feed on the quick widget opens the Feed sheet

✅ **Holds.** Tapping Feed on the 260 × 100 quick widget opened the app on Home ("Baby", "Last fed" dimmed behind) with the Feed sheet up. Its heading shows "Feed" with "8:26 AM" beneath, and the screen reader names the window "Feed · 8:26 AM", matching the phone's clock of 8:26 AM at the tap.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feed on the quick widget opens the Feed sheet
Given a 3×1 widget at 260 × 100
When the parent taps its Feed
Then the app opens on Home with the Feed sheet, titled "Feed ·" the time now
```

**Test data**

- the 3×1 widget set to 260 × 100 on the phone's home screen
- first-run onboarding skipped, with no feeds logged for the baby

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: right-click at 159,303<br>
   <img src="step-02.png" width="512" alt="step 2: after: right-click at 159,303">

3. after: click at 159,292<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,292">

4. 👁 watched, 1.1 s after click at 93,303<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 93,303">

5. 👁 watched, 2.1 s after click at 93,303<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 93,303">

6. 👁 watched, click at 159,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 159,429">

7. after: click at 93,303<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 93,303">

8. after: click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 288,23">

9. after: click at 265,322<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 265,322">

10. after: click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,712">

11. 👁 watched, 1.1 s after click at 93,303<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 93,303">

12. 👁 watched, 2.1 s after click at 93,303<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 93,303">

13. 👁 watched, 3.1 s after click at 93,303<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 93,303">

**The screen it ended on**, after: click at 93,303

<img src="final.png" width="512" alt="Feed on the quick widget opens the Feed sheet: the final screen">
