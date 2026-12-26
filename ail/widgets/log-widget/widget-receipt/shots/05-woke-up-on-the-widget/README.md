# WidgetReceipt · Woke up on the widget

✅ **Holds.** After one tap on the 4×2 widget's Woke up at 8:18 AM, its status row reads "Woke up at 8:18 AM" (the phone's clock read 8:18 AM at that moment) with Undo at the end, and the screen reader list speaks it as "Undo woke up · button".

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
- a sleep started 15 minutes ago (8:03 AM, Sat 26 Dec), still running, logged through the phone's Logs box on a fresh US install

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 15m to now” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 15m to now” at 630,489">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 161,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 161,712">

5. 👁 watched, 0.6 s after click at 252,165<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 252,165">

6. 👁 watched, 1.1 s after click at 252,165<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 252,165">

7. 👁 watched, 1.6 s after click at 252,165<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 252,165">

8. 👁 watched, 2.1 s after click at 252,165<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 252,165">

9. 👁 watched, 2.6 s after click at 252,165<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 252,165">

10. 👁 watched, 3.1 s after click at 252,165<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 252,165">

**The screen it ended on**, after: click at 252,165

<img src="final.png" width="512" alt="Woke up on the widget: the final screen">
