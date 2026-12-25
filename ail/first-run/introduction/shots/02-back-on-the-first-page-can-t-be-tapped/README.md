# Introduction · back on the first page can't be tapped

✅ **Holds.** On "Welcome to Pooparazzi" (Page 1 of 6), the screen reader lists "Skip · button" and "Next · button", both enabled, and "Back · button, disabled". Tapping Back's place under Next left the app on Page 1 of 6. Tapping Next turned to page 2, "Sleep", and Back there returned to page 1. Skip was not tapped; it is shown and listed as an enabled button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back on the first page can't be tapped
Given the introduction on its first page
Then Skip and Next can be tapped, and Back is there but can't be tapped
```

**Test data**

- a fresh US install, with Your baby skipped to reach the introduction's first page

**Steps** (9)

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

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 160,605<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,605">

9. after: click at 160,651<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,651">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="back on the first page can't be tapped: the final screen">
