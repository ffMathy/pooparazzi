# WidgetReceipt · a feed logged from the widget's sheet leaves the receipt

✅ **Holds.** After logging Food from the sheet opened by the widget's Feed button, the 4×2 widget's Feed reads "just now" (within the feed's minute), and its status row still reads "Woke up at 12:04 PM", the wake-up's time, with Undo (spoken "Undo woke up").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed logged from the widget's sheet leaves the receipt
Given a sleep started 15 minutes ago, just ended with the widget's Woke up
When the parent logs Food from the widget's Feed button
Then the widget's Feed reads the clock minutes since the feed ("just now" within its minute), and the status row still reads "Woke up at" the wake-up's time, with Undo
```

**Test data**

- typed “sleep 15m to now”
- a new US install with a sleep started 15 minutes ago (11:49 AM), still running
- that sleep ended at 12:04 PM with the 4×2 widget's Woke up
- a Food feed logged at 12:04 PM from the sheet opened by the widget's Feed button

**Steps** (11)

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

7. after: click at 710,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 710,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. after: click at 66,163<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 66,163">

10. after: click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 830,712">

11. after: click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="a feed logged from the widget's sheet leaves the receipt: the final screen">
