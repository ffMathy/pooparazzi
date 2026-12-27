# WidgetReceipt · Woke up on the widget

✅ **Holds.** After one tap on Woke up, the 4×2 widget's status row reads "Woke up at 2:07 AM", matching the phone's clock (2:07 AM), with "Undo" at its end; the screen reader list reads "Undo woke up · button".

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
- a sleep started 15 minutes ago (Sun 27 Dec 01:52), still running, logged through the Logs box on a new US phone

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 15m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 15m to now” at 630,490">

3. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.2 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,712">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. 👁 watched, 0.9 s after click at 252,163<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.9 s after click at 252,163">

10. 👁 watched, 1.7 s after click at 252,163<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.7 s after click at 252,163">

11. 👁 watched, 2.5 s after click at 252,163<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.5 s after click at 252,163">

12. 👁 watched, 3.3 s after click at 252,163<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.3 s after click at 252,163">

13. 👁 watched, 4.1 s after click at 252,163<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 4.1 s after click at 252,163">

**The screen it ended on**, after: click at 252,163

<img src="final.png" width="512" alt="Woke up on the widget: the final screen">
