# QuickWidget · the sleep button logs in place

✅ **Holds.** After one tap on Start sleep on the 260 × 100 widget, its sleep button read "Woke up", the screen reader list spoke it as "Woke up, end sleep", and the widget showed no receipt (seen on the home screen in the earlier steps). The app's Home now reads "Asleep", just now, since 10:00 PM.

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

- typed “feed 3h; sleep 2h to 1h”
- a feed logged 3 hours ago (7:00 PM)
- a finished sleep from 2 hours to 1 hour ago (8:00 PM to 9:00 PM), so the baby was awake
- a sleep started at 10:00 PM from the 3×1 widget's Start sleep

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 3h; sleep 2h to 1h” at 600,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 3h; sleep 2h to 1h” at 600,451">

3. after: click at 956,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,453">

4. after: type “feed 3h; sleep 2h to 1h” at 600,451<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 3h; sleep 2h to 1h” at 600,451">

5. 👁 watched, 3.2 s after click at 356,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 356,712">

6. 👁 watched, 6.2 s after click at 356,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 356,712">

7. 👁 watched, click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,712">

8. after: click at 356,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 356,712">

9. 👁 watched, 1.1 s after click at 226,303<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 226,303">

10. 👁 watched, 2.1 s after click at 226,303<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 226,303">

11. 👁 watched, scroll down at 600,110<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, scroll down at 600,110">

12. after: click at 226,303<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 226,303">

**The screen it ended on**, after: click at 102,395

<img src="final.png" width="512" alt="the sleep button logs in place: the final screen">
