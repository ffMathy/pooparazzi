# WidgetReceipt · the background opens the receipt in the app

✅ **Holds.** Tapping the widget outside its buttons opened the app on Home with the receipt sheet. Its window title is "Woke up · 1:24 AM" (on screen the heading is "Woke up", with "1:24 AM · Slept 16m" under it). The sleep ran from 1:08 AM to 1:24 AM, so 16m is its length; it was set up as 15 minutes and the clock moved on a minute before Woke up was tapped. The sheet has Undo, the nudges −15m, −10m, −5m and +5m (+5m dimmed), Edit and Done.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the background opens the receipt in the app
Given a sleep just ended with the widget's Woke up, 15 minutes after it started
When the parent taps the widget outside its buttons
Then the app opens on Home with the receipt titled "Woke up ·" the time now, reading "Slept" the sleep's length, with Undo, the nudges, Edit and Done
```

**Test data**

- a sleep started 15 minutes earlier, at 1:08 AM, logged with the phone's New: US ("sleep 15m to now")
- that sleep ended at 1:24 AM with the 4×2 widget's Woke up

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 160,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,712">

4. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 160,712">

5. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 160,712">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: click at 710,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 710,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 830,712">

10. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 830,712">

11. 👁 watched, click at 160,227<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 160,227">

12. 👁 watched, 0.6 s after click at 160,227<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 160,227">

13. 👁 watched, 1.2 s after click at 160,227<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.2 s after click at 160,227">

14. 👁 watched, 1.7 s after click at 160,227<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.7 s after click at 160,227">

15. 👁 watched, click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 830,712">

16. 👁 watched, 0.7 s after click at 830,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.7 s after click at 830,712">

17. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 830,712">

18. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 830,712">

19. 👁 watched, 2.1 s after click at 830,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="the background opens the receipt in the app: the final screen">
