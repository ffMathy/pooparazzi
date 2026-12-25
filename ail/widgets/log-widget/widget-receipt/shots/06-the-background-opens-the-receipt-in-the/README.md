# WidgetReceipt · the background opens the receipt in the app

✅ **Holds.** After tapping the 4×2 widget's background, the app opened on Home ("Awake · 12:01 PM" behind the sheet) with the receipt "Woke up" / "12:01 PM · Slept 15m", its window titled "Woke up · 12:01 PM" to the screen reader. 12:01 PM is the phone's time now, and 15m is the sleep's length (11:46 AM to 12:01 PM). It shows Undo, the nudges −15m, −10m, −5m and +5m (dimmed), Edit and Done.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the background opens the receipt in the app
Given a sleep just ended with the widget's Woke up, 15 minutes after it started
When the parent taps the widget outside its buttons
Then the app opens on Home with the receipt titled "Woke up ·" the time now, reading "Slept" the sleep's length, with Undo, the nudges, Edit and Done
```

**Test data**

- a sleep started 15 minutes ago (11:46 AM), logged as the app was set up new for the US
- that sleep ended at 12:01 PM with the 4×2 widget's Woke up

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 160,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,712">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 710,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 710,712">

6. after: click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 830,712">

7. 👁 watched, 1.2 s after click at 160,226<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.2 s after click at 160,226">

8. 👁 watched, 2.2 s after click at 160,226<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.2 s after click at 160,226">

9. 👁 watched, click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 830,712">

10. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 830,712">

11. 👁 watched, 2.1 s after click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 830,712">

12. 👁 watched, 3.1 s after click at 830,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 830,712">

**The screen it ended on**, after: click at 160,226

<img src="final.png" width="512" alt="the background opens the receipt in the app: the final screen">
