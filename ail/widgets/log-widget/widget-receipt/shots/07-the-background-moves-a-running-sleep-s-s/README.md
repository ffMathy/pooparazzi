# WidgetReceipt · the background moves a running sleep's start

✅ **Holds.** The widget said "Sleep started at 2:09 AM", and after ten seconds its status row was empty. Tapping the widget's background opened the app on "Edit sleep", with Fell asleep at Today 2:09 AM, Woke up reading "Still asleep" (with End now), and no receipt shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the background moves a running sleep's start
Given a sleep started on the widget, its receipt gone after ten seconds
When the parent taps the widget outside its buttons
Then the app opens on "Edit sleep", with Fell asleep at the sleep's start and Woke up reading "Still asleep", and no receipt
```

**Test data**

- a fresh install (New: US) with onboarding skipped and no logs
- a running sleep started at 2:09 AM with Start sleep on the 4×2 widget

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,497<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,497">

3. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.6 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,712">

8. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 252,163">

9. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 252,163">

10. 👁 watched, wait 10 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, wait 10 s">

11. after: click at 252,163<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 252,163">

12. 👁 watched, 1.1 s after click at 160,84<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 160,84">

13. 👁 watched, 2.1 s after click at 160,84<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 160,84">

14. 👁 watched, 3.1 s after click at 160,84<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 160,84">

**The screen it ended on**, after: click at 160,84

<img src="final.png" width="512" alt="the background moves a running sleep's start: the final screen">
