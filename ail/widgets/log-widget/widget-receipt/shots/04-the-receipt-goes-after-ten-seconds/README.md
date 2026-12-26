# WidgetReceipt · the receipt goes after ten seconds

✅ **Holds.** After Start sleep was tapped on the 4×2 widget, the status row read "Sleep started at 8:18 AM" with Undo on the watched screens through 10.1 s. On the screen now the status row is empty (the screen reader list has no receipt or Undo either), and the sleep button still reads "Woke up" (&lt;1m).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the receipt goes after ten seconds
Given a sleep just started on the widget
When ten seconds pass
Then the status row is empty, and the sleep button still reads "Woke up"
```

**Test data**

- a freshly installed US app with onboarding skipped and the baby awake
- a sleep started at 8:18 AM with the 4×2 widget's Start sleep

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. 👁 watched, 1.1 s after click at 252,163<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 252,163">

7. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 252,163">

8. 👁 watched, 3.1 s after click at 252,163<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 252,163">

9. 👁 watched, 4.1 s after click at 252,163<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 4.1 s after click at 252,163">

10. 👁 watched, 5.1 s after click at 252,163<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 5.1 s after click at 252,163">

11. 👁 watched, 6.1 s after click at 252,163<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 6.1 s after click at 252,163">

12. 👁 watched, 7.1 s after click at 252,163<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 7.1 s after click at 252,163">

13. 👁 watched, 8.1 s after click at 252,163<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 8.1 s after click at 252,163">

14. 👁 watched, 9.1 s after click at 252,163<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 9.1 s after click at 252,163">

15. 👁 watched, 10.1 s after click at 252,163<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 10.1 s after click at 252,163">

**The screen it ended on**, after: click at 252,163

<img src="final.png" width="512" alt="the receipt goes after ten seconds: the final screen">
