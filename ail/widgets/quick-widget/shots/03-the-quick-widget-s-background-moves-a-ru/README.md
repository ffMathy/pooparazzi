# QuickWidget · the quick widget's background moves a running sleep's start

✅ **Holds.** Tapping the 3×1 widget's background, outside its buttons, opened the app on "Edit sleep". Fell asleep shows 3:17 AM, Today, which is the running sleep's logged start (03:17, 15 minutes before 03:32), and Woke up reads "Still asleep", with Duration 15m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the quick widget's background moves a running sleep's start
Given a sleep that started 15 minutes ago, and a 3×1 widget at 260 × 100
When the parent taps the widget outside its buttons
Then the app opens on "Edit sleep", with Fell asleep at the sleep's start and Woke up reading "Still asleep"
```

**Test data**

- typed “sleep 15m to now”
- a running sleep started 15 minutes ago (Sat 26 Dec 03:17, now 03:32), logged with "sleep 15m to now" on a new US phone
- a 3×1 quick widget at 260 × 100 on the home screen

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 15m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 15m to now” at 630,496">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,712">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. 👁 watched, 1.1 s after click at 58,303<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 58,303">

8. 👁 watched, 2.1 s after click at 58,303<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 58,303">

9. 👁 watched, 3.1 s after click at 58,303<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 58,303">

**The screen it ended on**, after: click at 58,303

<img src="final.png" width="512" alt="the quick widget's background moves a running sleep's start: the final screen">
