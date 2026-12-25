# WidgetReceipt · Start sleep on the widget logs at once

✅ **Holds.** After one tap on Start sleep on the 4×2 widget at 1:10 AM, its status row read "Sleep started at 1:10 AM" with Undo, spoken "Undo sleep start", and its sleep button read "Woke up". The phone stayed on its home screen, with no sheet opened. The app, opened afterwards, shows Home reading "Asleep", "just now", 1:10 AM (spoken "Asleep, less than a minute, since 1:10 AM"), with no sheet open.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Start sleep on the widget logs at once
Given a 4×2 widget, with the baby awake
When the parent taps its Start sleep
Then its status row reads "Sleep started at" the time now, with Undo, spoken "Undo sleep start"
And its sleep button reads "Woke up", and the app's Home reads "Asleep" since that time, without the app having opened a sheet
```

**Test data**

- a sleep started from the 4×2 widget at 1:10 AM, still running

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 2 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 2 s">

3. 👁 watched, 0.6 s after click at 252,162<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 252,162">

4. 👁 watched, 1.1 s after click at 252,162<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 252,162">

5. 👁 watched, 1.6 s after click at 252,162<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 252,162">

6. 👁 watched, 2.1 s after click at 252,162<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 252,162">

7. 👁 watched, 2.6 s after click at 252,162<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.6 s after click at 252,162">

8. 👁 watched, click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 830,712">

9. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 830,712">

10. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 830,712">

11. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 830,712">

12. 👁 watched, click at 102,390<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 102,390">

13. 👁 watched, 0.6 s after click at 102,390<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 102,390">

14. 👁 watched, 1.1 s after click at 102,390<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 102,390">

15. 👁 watched, 1.6 s after click at 102,390<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 102,390">

16. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 102,390">

17. 👁 watched, 2.6 s after click at 102,390<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 102,390">

18. 👁 watched, 3.1 s after click at 102,390<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 102,390">

19. 👁 watched, 3.6 s after click at 102,390<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.6 s after click at 102,390">

20. 👁 watched, click at 102,396<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 102,396">

21. 👁 watched, 0.6 s after click at 102,396<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 102,396">

22. 👁 watched, 1.1 s after click at 102,396<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 102,396">

23. 👁 watched, 1.6 s after click at 102,396<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 102,396">

24. 👁 watched, 2.1 s after click at 102,396<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 102,396">

25. 👁 watched, 2.6 s after click at 102,396<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.6 s after click at 102,396">

26. 👁 watched, 3.1 s after click at 102,396<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 102,396">

27. 👁 watched, 3.6 s after click at 102,396<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 3.6 s after click at 102,396">

28. 👁 watched, 4.1 s after click at 102,396<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 4.1 s after click at 102,396">

**The screen it ended on**, after: click at 252,162

<img src="final.png" width="512" alt="Start sleep on the widget logs at once: the final screen">
