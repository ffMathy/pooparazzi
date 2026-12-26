# LogWidget · a small log widget keeps only the icons

✅ **Holds.** The Log and status (4×2) widget, resized to 120 × 100, shows three narrow buttons with only their icons (bottle, diaper, moon) and no text. The screen reader list under "Log and status widget · 120 × 100" reads "Log feed · button", "Log diaper · button" and "Start sleep · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a small log widget keeps only the icons
Given a 4×2 widget resized to 120 × 100
Then its buttons show their icons only, spoken "Log feed", "Log diaper" and "Start sleep"
```

**Test data**

- a new US install with no logs
- the 4×2 Log and status widget resized to 120 × 100 from its long-press size menu

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: right-click at 159,84<br>
   <img src="step-02.png" width="512" alt="step 2: after: right-click at 159,84">

3. after: click at 159,469<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,469">

4. after: click at 956,498<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,498">

5. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 359,712">

6. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 359,712">

7. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.1 s after click at 359,712">

8. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 8.1 s after click at 359,712">

9. 👁 watched, click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 160,712">

10. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 160,712">

11. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 160,712">

12. after: click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 359,712">

13. after: right-click at 159,84<br>
   <img src="step-13.png" width="512" alt="step 13: after: right-click at 159,84">

14. 👁 watched, 1.1 s after click at 159,469<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,469">

15. 👁 watched, 2.1 s after click at 159,469<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 159,469">

**The screen it ended on**, after: click at 159,469

<img src="final.png" width="512" alt="a small log widget keeps only the icons: the final screen">
