# Widgets · Feed on a widget opens the Feed sheet

✅ **Holds.** Tapping the 4×2 widget's Feed button (spoken "Log feed") opened the app on Home, dimmed behind the Feed sheet. The sheet is headed "Feed" with 5:33 PM, the time of the tap, and the screen reader reads its title as "Feed · 5:33 PM". It offers Breast, Bottle, Food and Just the time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feed on a widget opens the Feed sheet
Given a 4×2 widget on the home screen
When the parent taps its Feed button, spoken "Log feed"
Then the app opens on Home with the Feed sheet, titled "Feed ·" the time now, with Breast, Bottle, Food and Just the time
```

**Test data**

- a freshly installed app (US region, backup off) with no feeds logged, onboarding skipped, and the 4×2 widget on the home screen

**Steps** (17)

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

6. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,429">

7. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 160,429">

8. 👁 watched, click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 288,23">

9. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 288,23">

10. 👁 watched, 2.1 s after click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 288,23">

11. 👁 watched, click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 160,712">

12. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 160,712">

13. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 160,712">

14. 👁 watched, click at 66,163<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 66,163">

15. 👁 watched, 1.1 s after click at 66,163<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 66,163">

16. 👁 watched, 2.1 s after click at 66,163<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 66,163">

17. 👁 watched, 3.1 s after click at 66,163<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 66,163">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="Feed on a widget opens the Feed sheet: the final screen">
