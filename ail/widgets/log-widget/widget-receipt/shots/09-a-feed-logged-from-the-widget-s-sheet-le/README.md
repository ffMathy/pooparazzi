# WidgetReceipt · a feed logged from the widget's sheet leaves the receipt

✅ **Holds.** After Food was logged from the widget's Feed sheet at 3:30 AM, the 4×2 widget's Feed reads "just now" (the phone's clock still says 3:30 AM), and its status row still reads "Woke up at 3:29 AM" with Undo (spoken "Undo woke up").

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
- a sleep started 15 minutes earlier, at 3:14 AM, still running when the app was set up
- that sleep ended at 3:29 AM with the 4×2 widget's Woke up
- a Food feed logged at 3:30 AM from the sheet the widget's Feed button opened

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 15m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 15m to now” at 630,490">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,712">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: click at 710,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 710,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. after: click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 830,712">

11. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 830,712">

12. 👁 watched, click at 66,163<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 66,163">

13. 👁 watched, 1.2 s after click at 66,163<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.2 s after click at 66,163">

14. 👁 watched, 2.2 s after click at 66,163<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.2 s after click at 66,163">

15. 👁 watched, click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 830,712">

16. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 830,712">

17. 👁 watched, click at 160,576<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 160,576">

18. 👁 watched, 1.1 s after click at 160,576<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 160,576">

19. 👁 watched, click at 160,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 160,712">

20. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 160,712">

21. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 160,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="a feed logged from the widget's sheet leaves the receipt: the final screen">
