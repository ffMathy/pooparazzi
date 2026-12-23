# WatchBottle · stepping the amount

✅ **Holds.** From "No amount", one tap on + made the amount read "0.5 fl oz", spoken "Amount, 0.5 fl oz". Stepped up to "10 fl oz", the screen reader panel lists "0.5 fl oz more · button, disabled", and one more tap on + left the amount at "10 fl oz".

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

- an unsaved bottle on the Bottle screen, stepped from No amount up to 10 fl oz with +

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 361,430<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 361,430">

3. after: scroll down at 227,320<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 227,320">

4. after: click at 361,394<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 361,394">

5. after: click at 361,394<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 361,394">

6. after: click at 361,394<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 361,394">

7. after: click at 361,394<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 361,394">

8. after: click at 361,394<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 361,394">

9. after: click at 361,394<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 361,394">

10. after: click at 361,394<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 361,394">

11. after: click at 361,394<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 361,394">

12. after: click at 361,394<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 361,394">

13. after: click at 361,394<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 361,394">

14. after: click at 361,394<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 361,394">

15. after: click at 361,394<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 361,394">

16. after: click at 361,394<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 361,394">

17. after: click at 361,394<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 361,394">

18. after: click at 361,394<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 361,394">

19. after: click at 361,394<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 361,394">

20. after: click at 361,394<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 361,394">

21. after: click at 361,394<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 361,394">

22. after: click at 361,394<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 361,394">

**The screen it ended on**, after: click at 361,394

<img src="final.png" width="512" alt="stepping the amount: the final screen">
