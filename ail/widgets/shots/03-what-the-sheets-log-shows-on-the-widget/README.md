# Widgets · what the sheets log shows on the widget

✅ **Holds.** After logging Food from the 4×2 widget's Feed button and a poop from its Diaper button at 9:43 PM, both read "just now", spoken "Log feed, Last feed just now" and "Log diaper, Last diaper just now". Once the minute turned to 9:44 PM, the widget shows Feed 1m and Diaper 1m, spoken "Log feed, Last feed 1 minute ago" and "Log diaper, Last diaper 1 minute ago".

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

- a Food feed logged 3 hours earlier (6:40 PM), left from the earlier setup
- a Food feed and a poop logged from the 4×2 widget at 9:41 PM
- a second Food feed and poop logged from the 4×2 widget at 9:43 PM, to see the minute turn

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,712">

3. after: click at 66,163<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 66,163">

4. after: click at 159,576<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,576">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. after: click at 159,163<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,163">

7. after: click at 231,566<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 231,566">

8. after: click at 234,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 234,647">

9. after: click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,712">

10. after: let 1 min pass<br>
   <img src="step-10.png" width="512" alt="step 10: after: let 1 min pass">

11. after: click at 66,163<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 66,163">

12. after: wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1 s">

13. after: click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,712">

14. after: click at 159,163<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,163">

15. after: click at 231,566<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 231,566">

16. after: click at 234,647<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 234,647">

17. after: click at 160,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 160,712">

18. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 5.1 s after wait 1 s">

19. 👁 watched, 10.1 s after wait 1 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 10.1 s after wait 1 s">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="what the sheets log shows on the widget: the final screen">
