# WidgetReceipt · Woke up on the widget

✅ **Holds.** After one tap on the 4×2 widget's Woke up, its status row reads "Woke up at 1:23 AM", matching the phone's clock (1:23 AM), with "Undo" at the end of the row; the screen reader list reads "Undo woke up · button".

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
- a sleep started 15 minutes ago (1:08 AM), still running, logged through the phone's Logs box ("sleep 15m to now") on a new US install

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 15m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 15m to now” at 630,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “sleep 15m to now” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 15m to now” at 630,496">

5. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 359,712">

6. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 359,712">

7. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.1 s after click at 359,712">

8. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 8.1 s after click at 359,712">

9. 👁 watched, click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 160,712">

10. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 160,712">

11. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 160,712">

12. after: click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 359,712">

13. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 252,163">

14. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 252,163">

15. 👁 watched, 3.1 s after click at 252,163<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 252,163">

16. 👁 watched, 4.1 s after click at 252,163<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 4.1 s after click at 252,163">

**The screen it ended on**, after: click at 252,163

<img src="final.png" width="512" alt="Woke up on the widget: the final screen">
