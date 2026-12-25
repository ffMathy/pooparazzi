# WidgetReceipt · Woke up on the widget

✅ **Holds.** After tapping Woke up once on the 4×2 widget (358 × 208), its status row reads "Woke up at 5:49 PM", matching the phone's clock of 5:49 PM, with "Undo" at the end of the row; the screen reader list reads it as "Undo woke up · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Woke up on the widget
Given a 4×2 widget, and a sleep started 15 minutes ago on Home
When the parent taps the widget's Woke up
Then its status row reads "Woke up at" the time now, with Undo, spoken "Undo woke up"
```

**Test data**

- typed “sleep 15m to now”
- a running sleep started 15 minutes before the app was opened (Fri 25 Dec 17:33), logged through the harness's Logs box on a new US phone

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 15m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 15m to now” at 630,490">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,712">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 252,163">

8. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 252,163">

9. 👁 watched, 3.1 s after click at 252,163<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 252,163">

**The screen it ended on**, after: click at 252,163

<img src="final.png" width="512" alt="Woke up on the widget: the final screen">
