# WidgetReceipt · Woke up on the widget

✅ **Holds.** After one tap on the 4×2 widget's Woke up, its status row reads "Woke up at 12:00 PM" while the phone's clock shows 12:00 PM, with Undo at the end of the row, and the screen reader list reads "Undo woke up · button".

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
- a sleep started 15 minutes ago (Fri 25 Dec 11:45), still running, logged through the phone's Logs box on a new US install

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 15m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 15m to now” at 630,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “sleep 15m to now” at 630,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 15m to now” at 630,490">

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

12. 👁 watched, click at 252,165<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 252,165">

13. 👁 watched, 0.6 s after click at 252,165<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 252,165">

14. 👁 watched, 1.1 s after click at 252,165<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 252,165">

15. 👁 watched, 1.6 s after click at 252,165<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 252,165">

16. 👁 watched, 2.1 s after click at 252,165<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 252,165">

17. 👁 watched, 2.6 s after click at 252,165<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 252,165">

18. 👁 watched, 3.1 s after click at 252,165<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 252,165">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="Woke up on the widget: the final screen">
