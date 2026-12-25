# WidgetReceipt · the background moves a running sleep's start

✅ **Holds.** After the widget's receipt had gone (status row empty), one tap on the widget's background opened the app on "Edit sleep": Fell asleep reads 6:38 AM, Today, the time the widget's receipt gave for the sleep's start; Woke up reads "Still asleep" with End now; no receipt is shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the background moves a running sleep's start
Given a sleep started on the widget, its receipt gone after ten seconds
When the parent taps the widget outside its buttons
Then the app opens on "Edit sleep", with Fell asleep at the sleep's start and Woke up reading "Still asleep", and no receipt
```

**Test data**

- a fresh US install with the baby awake, onboarding skipped
- a sleep started at 6:38 AM with Start sleep on the 4×2 widget, still running

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 957,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 957,498">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,712">

7. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 252,163">

8. 👁 watched, 4.1 s after click at 252,163<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 4.1 s after click at 252,163">

9. 👁 watched, 6.1 s after click at 252,163<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 6.1 s after click at 252,163">

10. 👁 watched, 8.1 s after click at 252,163<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 8.1 s after click at 252,163">

11. 👁 watched, wait 3 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, wait 3 s">

12. after: click at 252,163<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 252,163">

13. 👁 watched, 1.1 s after click at 160,84<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 160,84">

14. 👁 watched, 2.1 s after click at 160,84<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 160,84">

15. 👁 watched, 3.1 s after click at 160,84<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 3.1 s after click at 160,84">

**The screen it ended on**, after: click at 160,84

<img src="final.png" width="512" alt="the background moves a running sleep's start: the final screen">
