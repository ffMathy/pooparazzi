# Widgets · Feed on a widget opens the Feed sheet

✅ **Holds.** Tapping Feed on the 4×2 widget opened the app on Home ("Last fed 3 h 00 m" dimmed behind) with the Feed sheet, titled "Feed" with "9:40 PM" and read by the screen reader as "Feed · 9:40 PM", the phone's time now (Sun 27 Dec 21:40). It offers Breast, Bottle, Food and Just the time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feed on a widget opens the Feed sheet
Given a 4×2 widget on the home screen
When the parent taps its Feed button, spoken "Log feed"
Then the app opens on Home with the Feed sheet, titled "Feed ·" the time now, with Breast, Bottle, Food and Just the time
```

**Test data**

- typed “food 3h”
- a new US install without backup, with one Food feed logged 3 hours ago (Sun 27 Dec 18:40)

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3h” at 630,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3h” at 630,451">

3. after: click at 583,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 583,712">

4. 👁 watched, 3.1 s after click at 356,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3.1 s after click at 356,712">

5. 👁 watched, 6.1 s after click at 356,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 356,712">

6. 👁 watched, click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,712">

7. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 160,712">

8. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 160,712">

9. 👁 watched, click at 66,163<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 66,163">

10. 👁 watched, 1.1 s after click at 66,163<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 66,163">

11. 👁 watched, 2.2 s after click at 66,163<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.2 s after click at 66,163">

12. 👁 watched, 3.2 s after click at 66,163<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.2 s after click at 66,163">

**The screen it ended on**, after: click at 356,712

<img src="final.png" width="512" alt="Feed on a widget opens the Feed sheet: the final screen">
