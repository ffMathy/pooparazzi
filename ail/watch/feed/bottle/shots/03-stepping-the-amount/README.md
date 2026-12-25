# WatchBottle · stepping the amount

✅ **Holds.** From "No amount", one tap on "0.5 fl oz more" made the amount read "0.5 fl oz", spoken "Amount, 0.5 fl oz". Stepped up to "10 fl oz", the button is spoken "0.5 fl oz more · button, disabled", and another tap on it left the amount at "10 fl oz".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: stepping the amount
Given Bottle with no amount
When the parent taps "0.5 fl oz more"
Then the amount reads "0.5 fl oz", spoken "Amount, 0.5 fl oz"
And at "10 fl oz" "0.5 fl oz more" can't be tapped
```

**Test data**

- an unsaved bottle with neither Milk nor Formula chosen, its amount stepped from No amount up to 10 fl oz

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 361,418<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 361,418">

3. after: scroll down at 227,320<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 227,320">

4. after: click at 361,394<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 361,394">

5. after: click at 361,394<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 361,394">

6. after: double-click at 361,394<br>
   <img src="step-06.png" width="512" alt="step 6: after: double-click at 361,394">

7. after: double-click at 361,394<br>
   <img src="step-07.png" width="512" alt="step 7: after: double-click at 361,394">

8. after: double-click at 361,394<br>
   <img src="step-08.png" width="512" alt="step 8: after: double-click at 361,394">

9. after: double-click at 361,394<br>
   <img src="step-09.png" width="512" alt="step 9: after: double-click at 361,394">

10. after: double-click at 361,394<br>
   <img src="step-10.png" width="512" alt="step 10: after: double-click at 361,394">

11. after: double-click at 361,394<br>
   <img src="step-11.png" width="512" alt="step 11: after: double-click at 361,394">

12. after: double-click at 361,394<br>
   <img src="step-12.png" width="512" alt="step 12: after: double-click at 361,394">

13. after: double-click at 361,394<br>
   <img src="step-13.png" width="512" alt="step 13: after: double-click at 361,394">

14. after: click at 361,394<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 361,394">

**The screen it ended on**, after: click at 361,394

<img src="final.png" width="512" alt="stepping the amount: the final screen">
