# Widgets · the widget's background opens Home

✅ **Holds.** Tapping the 4×2 widget outside its buttons opened the app on Home: "Baby", "Last fed – No feeds yet", the Today summary, and the Feed, Diaper and Start sleep buttons. No Feed, Diaper or other sheet is open, on the screen or in the screen reader's list.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the widget's background opens Home
Given a 4×2 widget on the home screen, with nothing just logged on it and the baby awake
When the parent taps the widget outside its buttons
Then the app opens on Home, with no sheet
```

**Test data**

- a freshly installed US phone with onboarding and the welcome tour skipped: baby "Baby", awake, nothing just logged
- a 4×2 widget on the home screen for that baby

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 533,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 533,712">

3. 👁 watched, 3.1 s after click at 358,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 358,712">

4. 👁 watched, 6.1 s after click at 358,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 358,712">

5. 👁 watched, click at 605,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 605,712">

6. after: click at 358,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 358,712">

7. 👁 watched, 4.1 s after click at 358,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 4.1 s after click at 358,712">

8. 👁 watched, click at 160,429<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 160,429">

9. 👁 watched, 1.6 s after click at 160,429<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 160,429">

10. 👁 watched, click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 288,23">

11. 👁 watched, 1.7 s after click at 288,23<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.7 s after click at 288,23">

12. 👁 watched, click at 160,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 160,712">

13. 👁 watched, 1.6 s after click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 160,712">

14. 👁 watched, click at 160,84<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 160,84">

15. 👁 watched, 1.2 s after click at 160,84<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.2 s after click at 160,84">

16. 👁 watched, 2.2 s after click at 160,84<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.2 s after click at 160,84">

17. 👁 watched, 3.2 s after click at 160,84<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.2 s after click at 160,84">

18. 👁 watched, 4.2 s after click at 160,84<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 4.2 s after click at 160,84">

**The screen it ended on**, after: click at 358,712

<img src="final.png" width="512" alt="the widget's background opens Home: the final screen">
