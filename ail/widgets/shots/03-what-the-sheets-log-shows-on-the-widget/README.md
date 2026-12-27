# Widgets · what the sheets log shows on the widget

✅ **Holds.** At 1:59 AM the 4×2 widget's Feed reads "1m" for the Food logged at 1:58, spoken "Log feed, Last feed 1 minute ago" (the minute had turned), and its Diaper reads "just now" for the poop logged at 1:59, spoken "Log diaper, Last diaper just now".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what the sheets log shows on the widget
Given a 4×2 widget on the home screen
When the parent logs Food from its Feed button and a poop from its Diaper button
Then the widget's Feed reads how long since the feed in clock minutes ("just now" within its minute), spoken "Log feed, Last feed just now" ("Last feed 1 minute ago" once the minute turns)
And its Diaper reads how long since the poop the same way, spoken "Log diaper, Last diaper just now"
```

**Test data**

- a fresh US install with onboarding skipped
- a Food feed logged at 1:58 AM from the 4×2 widget's Feed button
- a poop diaper logged at 1:59 AM from the 4×2 widget's Diaper button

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

6. after: click at 66,163<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 66,163">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,712">

9. after: click at 159,163<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,163">

10. after: click at 231,566<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 231,566">

11. after: click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 234,647">

12. 👁 watched, 0.6 s after click at 160,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 160,712">

13. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 160,712">

14. 👁 watched, 1.6 s after click at 160,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 160,712">

15. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 160,712">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="what the sheets log shows on the widget: the final screen">
