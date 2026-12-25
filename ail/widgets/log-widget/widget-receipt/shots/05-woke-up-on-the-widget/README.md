# WidgetReceipt · Woke up on the widget

✅ **Holds.** After one tap on Woke up, the 4×2 widget's status row reads "Woke up at 6:15 PM", matching the phone's clock (6:15 PM), with "Undo" at its end. The screen reader list reads it as "Undo woke up · button".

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
- a sleep started 15 minutes earlier (Fri 25 Dec 17:59), still running, logged through the phone's Logs box on a new US install

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 15m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 15m to now” at 630,490">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 161,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 161,712">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. 👁 watched, 0.6 s after click at 252,163<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 252,163">

8. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 252,163">

9. 👁 watched, 1.6 s after click at 252,163<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 252,163">

10. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 252,163">

11. 👁 watched, 2.6 s after click at 252,163<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 252,163">

12. 👁 watched, 3.1 s after click at 252,163<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 252,163">

**The screen it ended on**, after: click at 252,163

<img src="final.png" width="512" alt="Woke up on the widget: the final screen">
