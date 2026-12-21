# Introduction · the introduction from settings

✅ **Holds.** Tapping Introduction under About opened the introduction on "Welcome to Pooparazzi", and Back on its first page returned to Settings. I opened it again and tapped Next, which turned to "Sleep". Back now shows "Welcome to Pooparazzi" again, with the dots at "Page 1 of 6" and Back disabled.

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

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: scroll down at 160,500<br>
   <img src="step-04.png" width="512" alt="step 4: after: scroll down at 160,500">

5. after: click at 159,591<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,591">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: click at 175,711<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 175,711">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: click at 159,591<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,591">

10. after: click at 159,605<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,605">

**The screen it ended on**, after: click at 175,711

<img src="final.png" width="512" alt="the introduction from settings: the final screen">
