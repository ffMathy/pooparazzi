# WidgetReceipt · a feed logged from the widget's sheet leaves the receipt

✅ **Holds.** After logging Food from the Feed sheet opened by the 4×2 widget's Feed button, the widget's Feed reads "just now" (feed at 6:18 PM, phone clock 6:18 PM), and its status row still reads "Woke up at 6:18 PM" with Undo (spoken "Undo woke up").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed logged from the widget's sheet leaves the receipt
Given a sleep started 15 minutes ago, just ended with the widget's Woke up
When the parent logs Food from the widget's Feed button
Then the widget's Feed reads the clock minutes since the feed ("just now" within its minute), and the status row still reads "Woke up at" the wake-up's time, with Undo
```

**Test data**

- typed “sleep 15m to now”
- a sleep started 15 minutes before now (6:02 PM), running, on a newly installed US phone
- that sleep ended with the 4×2 widget's Woke up at 6:18 PM
- a Food feed at 6:18 PM, logged from the sheet the widget's Feed button opened
- the phone's clock set to stepped (0.85 s a step), so the ten-second receipt lasts between actions

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 15m to now” at 620,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 15m to now” at 620,490">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,712">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 710,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 710,712">

10. after: click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 830,712">

11. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 830,712">

12. 👁 watched, 2.1 s after click at 830,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 830,712">

13. 👁 watched, click at 66,163<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 66,163">

14. 👁 watched, 1.2 s after click at 66,163<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.2 s after click at 66,163">

15. 👁 watched, 2.2 s after click at 66,163<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.2 s after click at 66,163">

16. 👁 watched, click at 830,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 830,712">

17. 👁 watched, 1.2 s after click at 830,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.2 s after click at 830,712">

18. 👁 watched, 2.1 s after click at 830,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 830,712">

19. 👁 watched, click at 160,576<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 160,576">

20. 👁 watched, 1.1 s after click at 160,576<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 160,576">

21. 👁 watched, 2.1 s after click at 160,576<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 160,576">

22. 👁 watched, click at 160,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 160,712">

23. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 160,712">

24. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 160,712">

25. 👁 watched, 3.1 s after click at 160,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.1 s after click at 160,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="a feed logged from the widget's sheet leaves the receipt: the final screen">
