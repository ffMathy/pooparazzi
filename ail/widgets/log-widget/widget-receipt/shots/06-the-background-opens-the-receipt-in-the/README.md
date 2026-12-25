# WidgetReceipt · the background opens the receipt in the app

✅ **Holds.** Tapping the widget outside its buttons opened the app on Home (now "Awake &lt;1m · 5:49 PM") with the receipt sheet over it. The screen reader names the sheet "Woke up · 5:49 PM", the phone's time now; on screen this is the heading "Woke up" with "5:49 PM · Slept 15m" under it. 15m matches the sleep's length (5:34 to 5:49 PM). The sheet has Undo, the nudges −15m, −10m, −5m and +5m (+5m dimmed), Edit and Done. Home still showed "Asleep 15m" while the test clock stood still, and the receipt appeared after one clock step.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the background opens the receipt in the app
Given a sleep just ended with the widget's Woke up, 15 minutes after it started
When the parent taps the widget outside its buttons
Then the app opens on Home with the receipt titled "Woke up ·" the time now, reading "Slept" the sleep's length, with Undo, the nudges, Edit and Done
```

**Test data**

- a sleep started 15 minutes ago (5:34 PM), logged with New: US and "sleep 15m to now"
- that sleep ended at 5:49 PM with the widget's Woke up

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,712">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. after: click at 710,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 710,712">

9. after: click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 830,712">

10. 👁 watched, 1.2 s after click at 18,150<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.2 s after click at 18,150">

11. 👁 watched, 2.2 s after click at 18,150<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.2 s after click at 18,150">

12. 👁 watched, click at 830,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 830,712">

13. 👁 watched, 1.2 s after click at 830,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.2 s after click at 830,712">

14. 👁 watched, 2.1 s after click at 830,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 830,712">

15. 👁 watched, 3.1 s after click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 830,712">

**The screen it ended on**, after: click at 18,150

<img src="final.png" width="512" alt="the background opens the receipt in the app: the final screen">
