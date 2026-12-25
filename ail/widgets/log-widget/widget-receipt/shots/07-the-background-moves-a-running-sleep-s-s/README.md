# WidgetReceipt · the background moves a running sleep's start

✅ **Holds.** Tapping the widget's background opened the app on "Edit sleep", with Fell asleep at 12:03 PM (Today), the time the sleep was started on the widget, and Woke up reading "Still asleep" with End now. No receipt is shown: there is no "Sleep started" title and no Undo.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the background moves a running sleep's start
Given a sleep started on the widget, its receipt gone after ten seconds
When the parent taps the widget outside its buttons
Then the app opens on "Edit sleep", with Fell asleep at the sleep's start and Woke up reading "Still asleep", and no receipt
```

**Test data**

- a fresh US app with no earlier logs
- a running sleep started at 12:03 PM with the 4×2 widget's Start sleep, its receipt left to go after ten seconds

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,498">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,429">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 288,23">

10. after: click at 160,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,712">

11. 👁 watched, 2.1 s after click at 252,163<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 252,163">

12. 👁 watched, 4.1 s after click at 252,163<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.1 s after click at 252,163">

13. 👁 watched, 6.1 s after click at 252,163<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 6.1 s after click at 252,163">

14. 👁 watched, 8.1 s after click at 252,163<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 8.1 s after click at 252,163">

15. 👁 watched, 10.1 s after click at 252,163<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 10.1 s after click at 252,163">

16. after: click at 252,163<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 252,163">

17. 👁 watched, 1.1 s after click at 160,84<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 160,84">

18. 👁 watched, 2.1 s after click at 160,84<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 160,84">

19. 👁 watched, 3.1 s after click at 160,84<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 160,84">

**The screen it ended on**, after: click at 160,84

<img src="final.png" width="512" alt="the background moves a running sleep's start: the final screen">
