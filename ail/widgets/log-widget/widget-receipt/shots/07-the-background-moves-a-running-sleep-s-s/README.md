# WidgetReceipt · the background moves a running sleep's start

✅ **Holds.** After the receipt had gone from the 4×2 widget's status row, one tap on the widget's background opened the app on "Edit sleep": Fell asleep reads 6:16 PM, Today (the start the widget gave, "Sleep started at 6:16 PM"), Woke up reads "Still asleep", and no receipt is shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the background moves a running sleep's start
Given a sleep started on the widget, its receipt gone after ten seconds
When the parent taps the widget outside its buttons
Then the app opens on "Edit sleep", with Fell asleep at the sleep's start and Woke up reading "Still asleep", and no receipt
```

**Test data**

- a fresh US install with onboarding skipped and no logs
- a running sleep started at 6:16 PM with Start sleep on the 4×2 widget

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,498">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,712">

7. 👁 watched, 1.1 s after click at 252,164<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 252,164">

8. 👁 watched, 2.1 s after click at 252,164<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 252,164">

9. 👁 watched, 3.1 s after click at 252,164<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 252,164">

10. 👁 watched, wait 9 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, wait 9 s">

11. after: click at 252,164<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 252,164">

12. 👁 watched, 1.1 s after click at 160,84<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 160,84">

13. 👁 watched, 2.1 s after click at 160,84<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 160,84">

14. 👁 watched, 3.1 s after click at 160,84<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 160,84">

**The screen it ended on**, after: click at 160,84

<img src="final.png" width="512" alt="the background moves a running sleep's start: the final screen">
