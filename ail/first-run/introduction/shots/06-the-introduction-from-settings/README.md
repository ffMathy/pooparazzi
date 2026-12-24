# Introduction · the introduction from settings

✅ **Holds.** Tapping Introduction under Settings &gt; About opened the introduction on "Welcome to Pooparazzi" (Page 1 of 6), and going back on that first page returned to Settings. Opened again, Next showed "Sleep" (Page 2 of 6), and going back shows the first page again: "Welcome to Pooparazzi", "Page 1 of 6", with Back disabled.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the introduction from settings
Given Settings
When the parent taps Introduction under About
Then the introduction opens on "Welcome to Pooparazzi"
And going back on its first page returns to Settings
When the parent opens it again and goes back after Next
Then the first page shows again
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: scroll down at 160,500<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 160,500">

4. after: click at 150,312<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 150,312">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: click at 52,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,712">

7. after: click at 150,312<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 150,312">

8. after: wait 1.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1.5 s">

9. after: click at 160,605<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,605">

10. 👁 watched, 0.6 s after click at 52,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 52,712">

11. 👁 watched, 1.1 s after click at 52,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 52,712">

12. 👁 watched, 1.6 s after click at 52,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after click at 52,712">

**The screen it ended on**, after: click at 52,712

<img src="final.png" width="512" alt="the introduction from settings: the final screen">
