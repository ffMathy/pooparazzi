# Widgets · what the sheets log shows on the widget

✅ **Holds.** After logging Food from the 4×2 widget's Feed button and a poop from its Diaper button, the widget shows Feed "just now" and Diaper "just now", spoken "Log feed, Last feed just now" and "Log diaper, Last diaper just now". Earlier, once the minute had turned after the first Food, its Feed read "1m", spoken "Log feed, Last feed 1 minute ago".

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

- a fresh US install with the baby setup skipped
- a Food feed logged at 11:43 AM from the 4×2 widget's Feed button
- a poop logged at 11:44 AM from the 4×2 widget's Diaper button
- a second Food feed logged at 11:44 AM from the 4×2 widget's Feed button, to see "just now" within its minute

**Steps** (14)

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

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,712">

9. after: click at 159,163<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,163">

10. after: click at 232,566<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 232,566">

11. after: click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 234,647">

12. after: click at 160,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,712">

13. after: click at 66,163<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 66,163">

14. after: click at 160,576<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 160,576">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="what the sheets log shows on the widget: the final screen">
