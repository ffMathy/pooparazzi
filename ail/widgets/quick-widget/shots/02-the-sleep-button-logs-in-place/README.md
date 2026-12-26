# QuickWidget · the sleep button logs in place

✅ **Holds.** After one tap on Start sleep on the 260 × 100 widget, its sleep button read "Woke up", the screen reader list gave it as "Woke up, end sleep", and the widget showed only its three buttons, with no receipt. The app's Home now reads "Asleep", just now, since 8:24 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the sleep button logs in place
Given a 3×1 widget at 260 × 100, with the baby awake
When the parent taps its Start sleep
Then its sleep button reads "Woke up", spoken "Woke up, end sleep", and the app's Home reads "Asleep"
And the widget shows no receipt
```

**Test data**

- typed “sleep 3h to 1h”
- a finished sleep from 05:24 to 07:24 on Sat 26 Dec, so the baby was awake before the tap
- a running sleep started at 8:24 AM by the widget's Start sleep

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3h to 1h” at 600,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3h to 1h” at 600,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 3h to 1h” at 600,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 3h to 1h” at 600,490">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,712">

7. after: click at 226,303<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 226,303">

8. after: scroll down at 600,130<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 600,130">

**The screen it ended on**, after: click at 102,390

<img src="final.png" width="512" alt="the sleep button logs in place: the final screen">
