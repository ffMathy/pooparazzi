# QuickWidget · the sleep button logs in place

✅ **Holds.** After one tap on Start sleep, the 260 × 100 widget's sleep button read "Woke up", the screen reader list gave it as "Woke up, end sleep", and the widget showed only its three buttons, with no receipt. The app's Home now reads "Asleep", 1 m, since 5:54 PM.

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
- a finished sleep from 3 hours ago to 1 hour ago (14:54 to 16:54), so the baby was awake
- a running sleep started at 5:54 PM by the widget's Start sleep

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3h to 1h” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3h to 1h” at 630,489">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “sleep 3h to 1h” at 630,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 3h to 1h” at 630,497">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,712">

7. 👁 watched, 1.1 s after click at 225,302<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 225,302">

8. 👁 watched, 2.1 s after click at 225,302<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 225,302">

9. 👁 watched, scroll down at 600,130<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, scroll down at 600,130">

10. after: click at 225,302<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 225,302">

11. 👁 watched, 0.6 s after scroll down at 480,120<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after scroll down at 480,120">

12. 👁 watched, 1.1 s after scroll down at 480,120<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after scroll down at 480,120">

13. 👁 watched, click at 102,390<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 102,390">

14. 👁 watched, 1.1 s after click at 102,390<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 102,390">

15. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 102,390">

16. 👁 watched, 3.1 s after click at 102,390<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 102,390">

**The screen it ended on**, after: scroll down at 480,120

<img src="final.png" width="512" alt="the sleep button logs in place: the final screen">
