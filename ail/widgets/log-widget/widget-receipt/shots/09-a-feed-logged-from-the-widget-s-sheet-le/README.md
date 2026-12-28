# WidgetReceipt · a feed logged from the widget's sheet leaves the receipt

✅ **Holds.** After Food was logged from the widget's Feed sheet, the 4×2 widget's Feed reads "just now" (within the feed's minute), and its status row still reads "Woke up at 9:58 PM", the wake-up's time, with Undo (spoken "Undo woke up").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed logged from the widget's sheet leaves the receipt
Given a sleep started 15 minutes ago, just ended with the widget's Woke up
When the parent logs Food from the widget's Feed button
Then the widget's Feed reads the clock minutes since the feed ("just now" within its minute), and the status row still reads "Woke up at" the wake-up's time, with Undo
```

**Test data**

- typed “feed 3h; sleep 15m to now”
- a feed logged 3 hours ago (6:58 PM)
- a sleep started 15 minutes ago (9:43 PM), ended with the widget's Woke up at 9:58 PM
- Food logged at 9:58 PM from the widget's Feed sheet

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 3h; sleep 15m to now” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 3h; sleep 15m to now” at 630,444">

3. after: click at 956,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,453">

4. after: type “feed 3h; sleep 15m to now” at 630,444<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 3h; sleep 15m to now” at 630,444">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

6. after: click at 680,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 680,712">

7. after: click at 784,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 784,712">

8. after: click at 252,164<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 252,164">

9. after: click at 784,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 784,712">

10. after: click at 784,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 784,712">

11. after: click at 159,576<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,576">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="a feed logged from the widget's sheet leaves the receipt: the final screen">
